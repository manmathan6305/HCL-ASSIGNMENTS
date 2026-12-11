# Assignment 5 — SQL and Database

Relational database design, SQL querying, aggregation, and transaction control demonstrated on a student-course enrollment schema (`Student`, `Course`, `Enrollment`).

## Project Structure

```text
assignments/assignment5/
├── README.md
├── SCHEMA_AND_EXPLANATION.md
├── QUERY_OUTPUTS.txt
└── student_database.sql
```

## Objectives Covered
1. **Schema & Constraints:** Created `Student`, `Course`, and `Enrollment` tables with primary keys, foreign keys (`ON UPDATE CASCADE`, `ON DELETE RESTRICT`), `UNIQUE`, and `CHECK` constraints.
2. **Seed Data:** Inserted 12 student records, 6 course records, and 16 enrollment records (leaving `S112` unenrolled and `ME102` empty initially to exercise `LEFT JOIN` and `HAVING`).
3. **Filtering Queries:** `SELECT` queries using `WHERE`, `IN`, `BETWEEN`, and `LIKE`.
4. **Joins:** `INNER JOIN` (active enrollments) and `LEFT JOIN` (all students including unenrolled `S112`).
5. **Course-Wise Report:** `GROUP BY`, `HAVING`, `COUNT`, and `AVG` over course enrollments.
6. **Transactions:** `COMMIT` (atomic enrollment + GPA update) and `ROLLBACK` (reverting tentative insert and GPA overwrite).

## How to Run

### Option 1 — MySQL 8.0 / MySQL Workbench / MySQL Shell
Open [student_database.sql](student_database.sql) in MySQL Workbench and execute the script, or run in MySQL CLI / Shell:
```powershell
mysql -u root -p < assignments/assignment5/student_database.sql
```

### Option 2 — Submission Artifacts
- [student_database.sql](student_database.sql) — Full DDL, seed data, queries, and `COMMIT`/`ROLLBACK` transactions.
- [SCHEMA_AND_EXPLANATION.md](SCHEMA_AND_EXPLANATION.md) — Mermaid & ASCII ER schema diagrams, 1NF–3NF normalization notes, and transaction behavior explanation.
- [QUERY_OUTPUTS.txt](QUERY_OUTPUTS.txt) — Captured query and transaction verification outputs (executed against SQLite 3.45.3 with `PRAGMA foreign_keys = ON;`).
