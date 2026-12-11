# Assignment 5 — Schema Diagram, Normalization & Transaction Behavior

## 1. Entity-Relationship (ER) Schema Diagram

### Visual ER Diagram (Mermaid)
```mermaid
erDiagram
    STUDENT {
        int student_id PK
        varchar roll_code UK
        varchar full_name
        varchar email UK
        varchar department
        int admission_year
        decimal gpa
    }
    COURSE {
        int course_id PK
        varchar course_code UK
        varchar course_name
        varchar department
        int credits
    }
    ENROLLMENT {
        int enrollment_id PK
        int student_id FK
        int course_id FK
        varchar semester
        int marks
        varchar enrollment_status
    }

    STUDENT ||--o{ ENROLLMENT : "enrolls in"
    COURSE ||--o{ ENROLLMENT : "has"
```

### Text Schema Diagram
```text
+--------------------------+       +------------------------------+       +--------------------------+
|         Student          |       |          Enrollment          |       |          Course          |
+--------------------------+       +------------------------------+       +--------------------------+
| PK  student_id (INT)     |<--+   | PK  enrollment_id (INT)      |   +-->| PK  course_id (INT)      |
| UK  roll_code            |   +---| FK  student_id (INT)         |   |   | UK  course_code          |
|     full_name            |       | FK  course_id (INT)          |---+   |     course_name          |
| UK  email                |       |     semester                 |       |     department           |
|     department           |       |     marks (0..100)           |       |     credits (1..6)         |
|     admission_year       |       |     enrollment_status        |       +--------------------------+
|     gpa (0.00..10.00)    |       | UQ  (student_id, course_id)  |
+--------------------------+       +------------------------------+
```

- **Cardinality:** One `Student` can enroll in zero or many `Course` records (`1:N` to `Enrollment`), and one `Course` can have zero or many `Student` enrollments (`1:N` to `Enrollment`), resolving the `M:N` relationship through the associative `Enrollment` table.
- **Referential Integrity:** `Enrollment.student_id` references `Student.student_id` and `Enrollment.course_id` references `Course.course_id` (`ON UPDATE CASCADE`, `ON DELETE RESTRICT`), plus `UNIQUE (student_id, course_id)` prevents duplicate enrollments in the same course.

---

## 2. Normalization Explanation (1NF -> 2NF -> 3NF)

1. **First Normal Form (1NF):**
   Every column holds an atomic value—there are no repeating course lists (such as comma-separated course IDs inside `Student`) and every table defines a single-column primary key (`student_id`, `course_id`, `enrollment_id`).
2. **Second Normal Form (2NF):**
   All non-key attributes depend on the whole primary key rather than part of a composite key. Moving enrollment-specific attributes (`semester`, `marks`, `enrollment_status`) into `Enrollment` ensures student facts (`full_name`, `email`) depend strictly on `student_id` and course facts (`course_name`, `credits`) depend strictly on `course_id`.
3. **Third Normal Form (3NF):**
   There are no transitive dependencies between non-key attributes. For example, `course_name` and `credits` are stored only once in `Course` rather than being duplicated in `Enrollment`, eliminating update, insertion, and deletion anomalies (a course can exist in `Course` even before any student enrolls in it, such as `ME102`).

---

## 3. Query Design Summary
- **Filtering (`WHERE`, `IN`, `BETWEEN`, `LIKE`):** Filters rows before grouping using exact predicates (`department = 'CSE'`), set membership (`IN ('CSE', 'IT')`), inclusive ranges (`marks BETWEEN 75 AND 95`), and prefix pattern matching (`full_name LIKE 'A%'`).
- **Joins (`INNER JOIN` vs `LEFT JOIN`):** `INNER JOIN` returns only the 16 matched `Student`-`Enrollment`-`Course` rows; `LEFT JOIN` preserves all 12 students, revealing `S112 (Kiran Rao)` with `NULL` course columns before enrollment.
- **Aggregation (`GROUP BY`, `HAVING`, `COUNT`, `AVG`):** `GROUP BY` summarizes enrollment counts and average marks per course, while `HAVING` filters groups *after* aggregation (`COUNT(e.enrollment_id) >= 2 AND AVG(e.marks) >= 75.00`), keeping only `AI501`, `DB301`, and `SE401`.

---

## 4. Transaction Behavior (`COMMIT` and `ROLLBACK`)

Database transactions group multiple SQL changes into an **atomic** unit of work (following **ACID** properties: Atomicity, Consistency, Isolation, Durability):

- **`COMMIT` Demonstration (`student_database.sql` Section 6a):**
  Enrolling `S112 (Kiran Rao)` into `DB301` (`INSERT INTO Enrollment`) and updating her GPA (`UPDATE Student SET gpa = 8.35`) execute inside one transaction. Calling `COMMIT` makes both changes permanent together—neither happens without the other.
- **`ROLLBACK` Demonstration (`student_database.sql` Section 6b):**
  Inserting a temporary student (`student_id = 99`, `'S999'`) and setting `student_id = 1`'s GPA to `0.00` take effect only in the active transaction's uncommitted view. Calling `ROLLBACK` discards every uncommitted change in that transaction, removing student `99` and restoring `S101`'s GPA cleanly to `8.80`.
