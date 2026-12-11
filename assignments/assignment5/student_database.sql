-- ============================================================================
-- Assignment 5 — SQL and Database
-- Target RDBMS: MySQL 8.0+ (ANSI SQL compatible; also tested via SQLite 3.45)
-- ============================================================================

CREATE DATABASE IF NOT EXISTS student_records_db;
USE student_records_db;

DROP TABLE IF EXISTS Enrollment;
DROP TABLE IF EXISTS Course;
DROP TABLE IF EXISTS Student;

-- ----------------------------------------------------------------------------
-- 1. Table Definitions (Primary Keys, Foreign Keys, and Check Constraints)
-- ----------------------------------------------------------------------------
CREATE TABLE Student (
    student_id     INT PRIMARY KEY,
    roll_code      VARCHAR(10)  NOT NULL UNIQUE,
    full_name      VARCHAR(100) NOT NULL,
    email          VARCHAR(120) NOT NULL UNIQUE,
    department     VARCHAR(50)  NOT NULL,
    admission_year INT          NOT NULL,
    gpa            DECIMAL(4,2) NOT NULL CHECK (gpa >= 0.00 AND gpa <= 10.00)
);

CREATE TABLE Course (
    course_id   INT PRIMARY KEY,
    course_code VARCHAR(15)  NOT NULL UNIQUE,
    course_name VARCHAR(100) NOT NULL,
    department  VARCHAR(50)  NOT NULL,
    credits     INT          NOT NULL CHECK (credits BETWEEN 1 AND 6)
);

CREATE TABLE Enrollment (
    enrollment_id     INT PRIMARY KEY,
    student_id        INT         NOT NULL,
    course_id         INT         NOT NULL,
    semester          VARCHAR(20) NOT NULL,
    marks             INT         NOT NULL CHECK (marks BETWEEN 0 AND 100),
    enrollment_status VARCHAR(20) NOT NULL DEFAULT 'ACTIVE',
    CONSTRAINT fk_enrollment_student
        FOREIGN KEY (student_id) REFERENCES Student(student_id)
        ON UPDATE CASCADE
        ON DELETE RESTRICT,
    CONSTRAINT fk_enrollment_course
        FOREIGN KEY (course_id) REFERENCES Course(course_id)
        ON UPDATE CASCADE
        ON DELETE RESTRICT,
    CONSTRAINT uq_student_course UNIQUE (student_id, course_id)
);

-- ----------------------------------------------------------------------------
-- 2. Seed Data (>= 10 Students and >= 5 Courses)
-- ----------------------------------------------------------------------------
INSERT INTO Student (student_id, roll_code, full_name, email, department, admission_year, gpa) VALUES
    (1,  'S101', 'Aarav Sharma',   'aarav.sharma@hcluniv.edu',   'CSE',  2023, 8.80),
    (2,  'S102', 'Diya Nair',      'diya.nair@hcluniv.edu',      'ECE',  2023, 6.40),
    (3,  'S103', 'Rohan Verma',    'rohan.verma@hcluniv.edu',    'CSE',  2024, 7.60),
    (4,  'S104', 'Meera Iyer',     'meera.iyer@hcluniv.edu',     'IT',   2022, 9.50),
    (5,  'S105', 'Kabir Patel',    'kabir.patel@hcluniv.edu',    'MECH', 2024, 6.90),
    (6,  'S106', 'Sneha Reddy',    'sneha.reddy@hcluniv.edu',    'IT',   2023, 5.80),
    (7,  'S107', 'Vikram Singh',   'vikram.singh@hcluniv.edu',   'CSE',  2022, 7.20),
    (8,  'S108', 'Ananya Das',     'ananya.das@hcluniv.edu',     'CSE',  2023, 9.10),
    (9,  'S109', 'Arjun Mehta',    'arjun.mehta@hcluniv.edu',    'ECE',  2024, 6.10),
    (10, 'S110', 'Priya Kulkarni', 'priya.kulkarni@hcluniv.edu', 'IT',   2023, 8.10),
    (11, 'S111', 'Devansh Joshi',  'devansh.joshi@hcluniv.edu',  'CSE',  2024, 7.40),
    (12, 'S112', 'Kiran Rao',      'kiran.rao@hcluniv.edu',      'MECH', 2024, 8.20);

INSERT INTO Course (course_id, course_code, course_name, department, credits) VALUES
    (101, 'CS101', 'Java Programming',         'CSE',  4),
    (102, 'DB301', 'Database Systems',         'CSE',  4),
    (103, 'SE401', 'Software Engineering',     'IT',   3),
    (104, 'AI501', 'Applied Machine Learning', 'CSE',  4),
    (105, 'EC205', 'Digital Electronics',      'ECE',  3),
    (106, 'ME102', 'Engineering Mechanics',    'MECH', 3);

INSERT INTO Enrollment (enrollment_id, student_id, course_id, semester, marks, enrollment_status) VALUES
    (1001, 1,  101, '2026-Sem1', 88, 'ACTIVE'),
    (1002, 1,  102, '2026-Sem1', 91, 'ACTIVE'),
    (1003, 2,  105, '2026-Sem1', 62, 'ACTIVE'),
    (1004, 3,  101, '2026-Sem1', 74, 'ACTIVE'),
    (1005, 4,  102, '2026-Sem1', 96, 'ACTIVE'),
    (1006, 4,  103, '2026-Sem1', 93, 'ACTIVE'),
    (1007, 4,  104, '2026-Sem1', 94, 'ACTIVE'),
    (1008, 6,  103, '2026-Sem1', 54, 'ACTIVE'),
    (1009, 7,  101, '2026-Sem1', 71, 'ACTIVE'),
    (1010, 8,  101, '2026-Sem1', 90, 'ACTIVE'),
    (1011, 8,  104, '2026-Sem1', 89, 'ACTIVE'),
    (1012, 9,  101, '2026-Sem1', 48, 'ACTIVE'),
    (1013, 10, 102, '2026-Sem1', 82, 'ACTIVE'),
    (1014, 10, 103, '2026-Sem1', 79, 'ACTIVE'),
    (1015, 11, 102, '2026-Sem1', 76, 'ACTIVE'),
    (1016, 5,  101, '2026-Sem1', 78, 'ACTIVE');

-- Note: Student 12 (Kiran Rao) and Course 106 (ME102) intentionally start
-- with no enrollments so LEFT JOIN and HAVING behavior are clearly visible.

-- ----------------------------------------------------------------------------
-- 3. SELECT Queries (WHERE, IN, BETWEEN, and LIKE)
-- ----------------------------------------------------------------------------

-- 3a. WHERE: High-achieving CSE students (GPA >= 8.00)
SELECT student_id, roll_code, full_name, department, gpa
FROM Student
WHERE department = 'CSE' AND gpa >= 8.00
ORDER BY gpa DESC;

-- 3b. IN: Courses offered by CSE or IT departments
SELECT course_id, course_code, course_name, department, credits
FROM Course
WHERE department IN ('CSE', 'IT')
ORDER BY course_id;

-- 3c. BETWEEN: Enrollments with marks between 75 and 95 (inclusive)
SELECT enrollment_id, student_id, course_id, marks
FROM Enrollment
WHERE marks BETWEEN 75 AND 95
ORDER BY marks DESC, enrollment_id;

-- 3d. LIKE: Students whose full name starts with 'A'
SELECT student_id, roll_code, full_name, email, department
FROM Student
WHERE full_name LIKE 'A%'
ORDER BY full_name;

-- ----------------------------------------------------------------------------
-- 4. JOIN Queries (INNER JOIN and LEFT JOIN)
-- ----------------------------------------------------------------------------

-- 4a. INNER JOIN: Enrolled student-course records
SELECT s.roll_code,
       s.full_name,
       c.course_code,
       c.course_name,
       e.semester,
       e.marks
FROM Enrollment e
INNER JOIN Student s ON e.student_id = s.student_id
INNER JOIN Course  c ON e.course_id  = c.course_id
ORDER BY s.roll_code, c.course_code;

-- 4b. LEFT JOIN: All students, including unenrolled students (NULL course fields)
SELECT s.roll_code,
       s.full_name,
       s.department AS student_dept,
       c.course_code,
       c.course_name,
       e.marks
FROM Student s
LEFT JOIN Enrollment e ON s.student_id = e.student_id
LEFT JOIN Course     c ON e.course_id  = c.course_id
ORDER BY s.roll_code, c.course_code;

-- ----------------------------------------------------------------------------
-- 5. Course-Wise Aggregate Report (GROUP BY, HAVING, COUNT, AVG)
-- ----------------------------------------------------------------------------

-- 5a. All courses summary (including courses with 0 or 1 enrollment)
SELECT c.course_code,
       c.course_name,
       COUNT(e.enrollment_id)    AS enrolled_students,
       ROUND(AVG(e.marks), 2)    AS average_marks
FROM Course c
LEFT JOIN Enrollment e ON c.course_id = e.course_id
GROUP BY c.course_id, c.course_code, c.course_name
ORDER BY enrolled_students DESC, c.course_code;

-- 5b. Course-wise report filtered by HAVING (>= 2 students and AVG >= 75.00)
SELECT c.course_code,
       c.course_name,
       COUNT(e.enrollment_id)    AS enrolled_students,
       ROUND(AVG(e.marks), 2)    AS average_marks
FROM Course c
INNER JOIN Enrollment e ON c.course_id = e.course_id
GROUP BY c.course_id, c.course_code, c.course_name
HAVING COUNT(e.enrollment_id) >= 2 AND AVG(e.marks) >= 75.00
ORDER BY average_marks DESC;

-- ----------------------------------------------------------------------------
-- 6. Transaction Demonstration (COMMIT and ROLLBACK)
-- ----------------------------------------------------------------------------

-- 6a. COMMIT Transaction: Enroll Kiran Rao (student_id = 12) in DB301 and update GPA
START TRANSACTION;

INSERT INTO Enrollment (enrollment_id, student_id, course_id, semester, marks, enrollment_status)
VALUES (1017, 12, 102, '2026-Sem1', 84, 'ACTIVE');

UPDATE Student
SET gpa = 8.35
WHERE student_id = 12;

COMMIT;

-- Verify committed state persists
SELECT s.roll_code, s.full_name, s.gpa, c.course_code, e.marks
FROM Student s
INNER JOIN Enrollment e ON s.student_id = e.student_id
INNER JOIN Course     c ON e.course_id  = c.course_id
WHERE s.student_id = 12;

-- 6b. ROLLBACK Transaction: Tentative insert & erroneous GPA reset undone
START TRANSACTION;

INSERT INTO Student (student_id, roll_code, full_name, email, department, admission_year, gpa)
VALUES (99, 'S999', 'Temp Test Student', 'temp.test@hcluniv.edu', 'CSE', 2025, 5.00);

UPDATE Student
SET gpa = 0.00
WHERE student_id = 1;

-- Uncommitted state visible inside transaction before rollback
SELECT student_id, roll_code, full_name, gpa
FROM Student
WHERE student_id IN (1, 99)
ORDER BY student_id;

ROLLBACK;

-- Verify rolled-back state: student 99 does not exist, student 1 GPA restored to 8.80
SELECT student_id, roll_code, full_name, gpa
FROM Student
WHERE student_id IN (1, 99)
ORDER BY student_id;
