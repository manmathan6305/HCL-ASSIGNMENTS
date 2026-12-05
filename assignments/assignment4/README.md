# Assignment 4 — Maven, IDE, and Debugging

Standard Maven Java 21 project (`com.hcl.assignments:student-grade-analyzer`) demonstrating external dependency management, Maven build lifecycle (`compile`, `test`, `package`), breakpoint debugging with `jdb`, and stack trace analysis.

## Project Structure

```text
assignments/assignment4/
├── pom.xml
├── README.md
├── DEBUGGING_REPORT.md
├── sample-output.jpg
├── TEST_AND_DEBUG_OUTPUT.txt
└── src
    ├── main/java/com/hcl/assignment4
    │   ├── App.java
    │   ├── GradeCalculator.java
    │   ├── StackTraceDemo.java
    │   └── Student.java
    └── test/java/com/hcl/assignment4
        └── GradeCalculatorTest.java
```

## External Dependencies (`pom.xml`)
- **`org.apache.commons:commons-lang3` (`3.18.0`)**: Normalizes whitespace/case and validates student records cleanly (`StringUtils`, `Validate`).
- **`org.junit.jupiter:junit-jupiter` (`5.10.2`, `test`)**: Runs automated JUnit 5 tests in `mvn test`.

## Maven Commands

From `assignments/assignment4/`:

```powershell
# Compile, test, and package
mvn clean compile
mvn test
mvn package

# Run packaged application
java -cp "target\student-grade-analyzer-1.0.0.jar;$env:USERPROFILE\.m2\repository\org\apache\commons\commons-lang3\3.18.0\commons-lang3-3.18.0.jar" com.hcl.assignment4.App
```

Or from the repository root (`HCL - ASSIGNMENTS`):

```powershell
mvn -f assignments/assignment4/pom.xml clean package
java -cp "assignments\assignment4\target\student-grade-analyzer-1.0.0.jar;$env:USERPROFILE\.m2\repository\org\apache\commons\commons-lang3\3.18.0\commons-lang3-3.18.0.jar" com.hcl.assignment4.App
```

## Sample Output
![Assignment 4 Output](sample-output.jpg)

## Submission Documents
- [pom.xml](pom.xml) — Maven build configuration and dependencies.
- [DEBUGGING_REPORT.md](DEBUGGING_REPORT.md) — Full submission report (dependency rationale, `jdb` breakpoint/variable inspection, defect fix, stack trace diagnosis, and reflection).
- [TEST_AND_DEBUG_OUTPUT.txt](TEST_AND_DEBUG_OUTPUT.txt) — Captured `mvn test`, `jdb`, `mvn clean package`, and application outputs.
