# HCL Assignments — Modern Java (8–21), Git, Maven, SQL & Spring Boot

Java 21, Git, Maven, SQL, and Spring Boot assignments demonstrating functional interfaces, Stream pipelines, `Optional`, Text Blocks, records, guarded `switch` expressions, Git collaboration workflows, Maven builds/debugging, relational SQL design, and layered Spring Boot REST APIs.

## Project Structure

```text
.
├── .gitignore
├── README.md
└── assignments
    ├── EXPLANATION.md
    ├── assignment1
    │   ├── Assignment1.java
    │   ├── Student.java
    │   └── sample-output.jpg
    ├── assignment2
    │   ├── Assignment2.java
    │   ├── Student.java
    │   └── sample-output.png
    ├── assignment3
    │   ├── CONFLICT_RESOLUTION.md
    │   ├── README.md
    │   ├── Sample_Output.png
    │   ├── Student.java
    │   ├── StudentRecordApp.java
    │   └── WORKFLOW_OUTPUT.txt
    ├── assignment4
    │   ├── DEBUGGING_REPORT.md
    │   ├── pom.xml
    │   ├── README.md
    │   ├── sample-output.jpg
    │   ├── TEST_AND_DEBUG_OUTPUT.txt
    │   └── src
    │       ├── main/java/com/hcl/assignment4
    │       │   ├── App.java
    │       │   ├── GradeCalculator.java
    │       │   ├── StackTraceDemo.java
    │       │   └── Student.java
    │       └── test/java/com/hcl/assignment4
    │           └── GradeCalculatorTest.java
    ├── assignment5
    │   ├── QUERY_OUTPUTS.txt
    │   ├── README.md
    │   ├── SCHEMA_AND_EXPLANATION.md
    │   └── student_database.sql
    └── assignment6
        ├── ARCHITECTURE.md
        ├── ENDPOINT_TEST_EVIDENCE.txt
        ├── openapi.json
        ├── pom.xml
        ├── README.md
        └── src
            ├── main
            │   ├── java/com/hcl/assignment6/
            │   └── resources/application.yml
            └── test
                └── java/com/hcl/assignment6/StudentControllerIntegrationTest.java
```

## Assignments Overview

### Assignment 1 — Functional Interfaces (`assignments/assignment1`)
- Defines an immutable `Student` record (`id`, `name`, `marks`) with validation and stores 12 students in a `List<Student>`.
- Filters students scoring `>= 50` using `Predicate<Student>`.
- Formats each matching student into a display string using `Function<Student, String>`.
- Prints the formatted results using `Consumer<String>`.

### Assignment 2 — Modern Java (8–21) (`assignments/assignment2`)
- Uses a single-pass Stream pipeline (`Collectors.teeing`, `Collectors.filtering`, `Collectors.summarizingInt`) to calculate passed count, highest mark, and average mark.
- Uses `Optional<Student>` to safely handle student ID lookups (found and not-found cases).
- Generates a formatted report using Java Text Blocks (`""" ... """`) and maps marks to letter grades with a Java 21 guarded `switch` expression.

### Assignment 3 — Git Fundamentals and Collaboration (`assignments/assignment3`)
- Configured a Java/Maven `.gitignore` at the repository root covering `target/`, `out/`, `*.class`, `*.jar`, IDE metadata, and OS files.
- Built `StudentRecordApp` (`Student` record + `StudentRecordApp`) on `main`, created feature branch `feature/honors-filter` to add average marks and honors-roll filtering (`marks >= 85`), committed, and merged via `--no-ff`.
- Created two divergent branches (`feature/grading-policy-a` and `feature/grading-policy-b`) modifying `PASS_MARK` and `POLICY_NOTE` to trigger a deliberate merge conflict, resolved it, and documented the process in [CONFLICT_RESOLUTION.md](assignments/assignment3/CONFLICT_RESOLUTION.md).
- Connected to remote `origin` (`https://github.com/manmathan6305/HCL-ASSIGNMENTS.git`) and recorded the full branch/merge commit graph, build output, and push/pull workflow in [WORKFLOW_OUTPUT.txt](assignments/assignment3/WORKFLOW_OUTPUT.txt).

### Assignment 4 — Maven, IDE, and Debugging (`assignments/assignment4`)
- Built a standard Maven Java 21 project (`com.hcl.assignments:student-grade-analyzer`) with `org.apache.commons:commons-lang3` (`3.18.0`) and `org.junit.jupiter:junit-jupiter` (`5.10.2`).
- Executed `mvn compile`, `mvn test` (5 JUnit 5 tests passing), and `mvn package` (`target/student-grade-analyzer-1.0.0.jar`).
- Debugged an integer-division defect in `GradeCalculator.calculatePassPercentage` via `jdb` breakpoints and variable inspection, and analyzed a multi-frame `NumberFormatException` stack trace in [DEBUGGING_REPORT.md](assignments/assignment4/DEBUGGING_REPORT.md) and [TEST_AND_DEBUG_OUTPUT.txt](assignments/assignment4/TEST_AND_DEBUG_OUTPUT.txt).

### Assignment 5 — SQL and Database (`assignments/assignment5`)
- Designed normalized `Student`, `Course`, and `Enrollment` tables (`1NF`–`3NF`) with primary keys, foreign keys, `UNIQUE`, and `CHECK` constraints in [student_database.sql](assignments/assignment5/student_database.sql).
- Seeded 12 students, 6 courses, and 16 enrollments, then wrote and verified `WHERE`/`IN`/`BETWEEN`/`LIKE`, `INNER JOIN`/`LEFT JOIN`, and `GROUP BY`/`HAVING`/`COUNT`/`AVG` queries.
- Demonstrated atomic `COMMIT` and `ROLLBACK` transactions and documented ER diagrams, normalization, and ACID behavior in [SCHEMA_AND_EXPLANATION.md](assignments/assignment5/SCHEMA_AND_EXPLANATION.md) and [QUERY_OUTPUTS.txt](assignments/assignment5/QUERY_OUTPUTS.txt).

### Assignment 6 — Spring Core, Spring Boot, and REST (`assignments/assignment6`)
- Developed a Spring Boot 3.3.5 REST service (`student-rest-service`) separating controller, service, repository, entity, and DTO responsibilities with H2/JPA persistence.
- Implemented `GET`, `POST`, `PUT`, `PATCH`, and `DELETE` endpoints under `/api/v1/students`, Bean Validation (`@Valid`), centralized `@RestControllerAdvice` error handling, and OpenAPI 3 / Swagger UI documentation.
- Verified with `mvn clean package` (`5/5` Spring Boot integration tests passing) and live endpoint probes recorded in [ENDPOINT_TEST_EVIDENCE.txt](assignments/assignment6/ENDPOINT_TEST_EVIDENCE.txt), [openapi.json](assignments/assignment6/openapi.json), and [ARCHITECTURE.md](assignments/assignment6/ARCHITECTURE.md).

### Submission Explanation
- See [assignments/EXPLANATION.md](assignments/EXPLANATION.md) for the one-page explanation of all functional interfaces and stream operations used (Assignments 1 & 2).
- See [assignments/assignment3/README.md](assignments/assignment3/README.md) and [assignments/assignment3/CONFLICT_RESOLUTION.md](assignments/assignment3/CONFLICT_RESOLUTION.md) for Assignment 3 Git workflow details.
- See [assignments/assignment4/README.md](assignments/assignment4/README.md) and [assignments/assignment4/DEBUGGING_REPORT.md](assignments/assignment4/DEBUGGING_REPORT.md) for Assignment 4 Maven and debugging details.
- See [assignments/assignment5/README.md](assignments/assignment5/README.md) and [assignments/assignment5/SCHEMA_AND_EXPLANATION.md](assignments/assignment5/SCHEMA_AND_EXPLANATION.md) for Assignment 5 ER diagrams, normalization, and transaction details.
- See [assignments/assignment6/README.md](assignments/assignment6/README.md) and [assignments/assignment6/ARCHITECTURE.md](assignments/assignment6/ARCHITECTURE.md) for Assignment 6 Spring Boot REST architecture and OpenAPI details.

## How to Compile and Run

Run from the repository root (`HCL - ASSIGNMENTS`):

```powershell
# Compile all assignments
javac -d out assignments/assignment1/*.java assignments/assignment2/*.java assignments/assignment3/*.java

# Run Assignment 1
java -cp out assignment1.Assignment1

# Run Assignment 2
java -cp out assignment2.Assignment2

# Run Assignment 3
java -cp out assignment3.StudentRecordApp

# Compile, test, package, and run Assignment 4 (Maven)
mvn -f assignments/assignment4/pom.xml clean package
java -cp "assignments\assignment4\target\student-grade-analyzer-1.0.0.jar;$env:USERPROFILE\.m2\repository\org\apache\commons\commons-lang3\3.18.0\commons-lang3-3.18.0.jar" com.hcl.assignment4.App

# Run Assignment 5 SQL script in MySQL 8.0
mysql -u root -p < assignments/assignment5/student_database.sql

# Build, test, and run Assignment 6 (Spring Boot REST)
mvn -f assignments/assignment6/pom.xml clean package
java -jar assignments/assignment6/target/student-rest-service-1.0.0.jar
```

## Sample Output

### Assignment 1
![Assignment 1 Output](assignments/assignment1/sample-output.jpg)

### Assignment 2
![Assignment 2 Output](assignments/assignment2/sample-output.png)

### Assignment 3
![Assignment 3 Output](assignments/assignment3/Sample_Output.png)

See [assignments/assignment3/WORKFLOW_OUTPUT.txt](assignments/assignment3/WORKFLOW_OUTPUT.txt) for the full Git branch, merge, conflict resolution, and remote push/pull workflow output.

### Assignment 4
![Assignment 4 Output](assignments/assignment4/sample-output.jpg)

See [assignments/assignment4/DEBUGGING_REPORT.md](assignments/assignment4/DEBUGGING_REPORT.md) and [assignments/assignment4/TEST_AND_DEBUG_OUTPUT.txt](assignments/assignment4/TEST_AND_DEBUG_OUTPUT.txt) for the full Maven output, `jdb` breakpoint inspection, and stack trace diagnosis.

### Assignment 5

```text
--- Query 5b (GROUP BY + HAVING: Courses with >= 2 Students and AVG >= 75.00) (3 row(s)) ---
+-------------+--------------------------+-------------------+---------------+
| course_code | course_name              | enrolled_students | average_marks |
+-------------+--------------------------+-------------------+---------------+
| AI501       | Applied Machine Learning | 2                 | 91.50         |
| DB301       | Database Systems         | 4                 | 86.25         |
| SE401       | Software Engineering     | 3                 | 75.33         |
+-------------+--------------------------+-------------------+---------------+
```

See [assignments/assignment5/QUERY_OUTPUTS.txt](assignments/assignment5/QUERY_OUTPUTS.txt) and [assignments/assignment5/SCHEMA_AND_EXPLANATION.md](assignments/assignment5/SCHEMA_AND_EXPLANATION.md) for all query outputs, ER diagrams, normalization, and transaction details.

### Assignment 6

```text
[INFO] Tests run: 5, Failures: 0, Errors: 0, Skipped: 0
[INFO] BUILD SUCCESS

POST   /api/v1/students      -> 201 Created (Location: /api/v1/students/6)
PATCH  /api/v1/students/6    -> 200 OK (marks: 93, gpa: 9.3, grade: A+)
POST   /api/v1/students (bad)-> 400 Bad Request (@Valid fieldErrors via @ControllerAdvice)
GET    /v3/api-docs          -> 200 OK (OpenAPI 3.0.1 spec)
```

See [assignments/assignment6/ENDPOINT_TEST_EVIDENCE.txt](assignments/assignment6/ENDPOINT_TEST_EVIDENCE.txt), [assignments/assignment6/openapi.json](assignments/assignment6/openapi.json), and [assignments/assignment6/ARCHITECTURE.md](assignments/assignment6/ARCHITECTURE.md) for full HTTP responses, OpenAPI spec, and architecture notes.
