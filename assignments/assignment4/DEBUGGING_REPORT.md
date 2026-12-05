# Assignment 4 — Maven, IDE, and Debugging

## 1. Assignment & Student Details
- **Assignment Number:** Assignment 4 — Maven, IDE, and Debugging
- **Student Name:** SMANMATHAN
- **Email:** manmadhansiva2005@gmail.com
- **Repository:** `https://github.com/manmathan6305/HCL-ASSIGNMENTS.git`
- **Module Path:** `assignments/assignment4/`

---

## 2. Problem Statement
Build a standard Maven Java 21 project (`student-grade-analyzer`) that integrates an external library dependency, runs Maven `compile`, `test`, and `package` lifecycle phases, demonstrates locating and fixing a logical defect via debugger breakpoints and variable inspection, and analyzes a multi-frame Java stack trace.

---

## 3. Approach & Project Structure
Created a standard Maven layout under `assignments/assignment4/`:

```text
assignments/assignment4/
├── pom.xml
├── README.md
├── DEBUGGING_REPORT.md
├── TEST_AND_DEBUG_OUTPUT.txt
└── src/
    ├── main/java/com/hcl/assignment4/
    │   ├── App.java
    │   ├── GradeCalculator.java
    │   ├── StackTraceDemo.java
    │   └── Student.java
    └── test/java/com/hcl/assignment4/
        └── GradeCalculatorTest.java
```

---

## 4. External Dependency Justification
- **`org.apache.commons:commons-lang3` (`3.18.0`, compile scope):**
  Student IDs and names originating from user input or CSV imports often contain inconsistent whitespace (`"  Aarav   Sharma "`), lowercase IDs (`" s101 "`), blank values, or out-of-range marks. `Student.java` uses `StringUtils.trimToNull`, `StringUtils.upperCase`, `StringUtils.normalizeSpace`, `Validate.notBlank`, and `Validate.inclusiveBetween` from `commons-lang3` to normalize and validate records safely without reimplementing null-safe string and validation boilerplate.
- **`org.junit.jupiter:junit-jupiter` (`5.10.2`, test scope):**
  Enables automated JUnit 5 unit tests executed by `maven-surefire-plugin` during `mvn test` and `mvn package`.

---

## 5. Implementation Summary
- **`Student.java`:** Immutable Java 21 record normalizing `id` / `name` and validating `marks` (`0..100`) using `commons-lang3`.
- **`GradeCalculator.java`:** Calculates `countPassed`, `findHighestMark`, `calculateAverage`, and `calculatePassPercentage`.
- **`StackTraceDemo.java`:** Parses CSV student rows (`parseCsvRecord`, `loadFromCsvLines`) and safely captures a `NumberFormatException` stack trace via `captureSampleStackTrace()`.
- **`App.java`:** Prints student roster analytics and the captured stack trace sample.
- **`GradeCalculatorTest.java`:** 5 JUnit 5 unit tests covering normalization, range validation, grade statistics, pass percentage, and stack trace generation.

---

## 6. Logical Defect Debugging Report (Breakpoints & Variable Inspection)

### Defect Introduced
In `GradeCalculator.calculatePassPercentage(List<Student>)`:
```java
int totalStudents = students.size();
int passedCount = (int) countPassed(students);
double ratio = passedCount / totalStudents;   // BUG: integer division before widening
double percentage = ratio * 100.0;
return percentage;
```

### Failing Test Evidence
Running `mvn test` reproduced the failure immediately:
```text
[ERROR] GradeCalculatorTest.calculatesPassPercentageAccurately:47 expected: <75.0> but was: <0.0>
```

### Debugger Session (`jdb` Breakpoint & Variable Inspection)
Set a line breakpoint at `com.hcl.assignment4.GradeCalculator:56` (`double percentage = ratio * 100.0;`) and stepped to line 57:
```text
Breakpoint hit: "thread=main", com.hcl.assignment4.GradeCalculator.calculatePassPercentage(), line=56 bci=35
56            double percentage = ratio * 100.0;

main[1] locals
Method arguments:
students = instance of java.util.ImmutableCollections$ListN(id=844)
Local variables:
totalStudents = 8
passedCount = 6
ratio = 0.0

main[1] next
57            return percentage;

main[1] locals
totalStudents = 8
passedCount = 6
ratio = 0.0
percentage = 0.0
```

### Root Cause & Correction
- **Root Cause:** Both `passedCount` (`6`) and `totalStudents` (`8`) are `int` values, so `passedCount / totalStudents` performs integer division (`6 / 8 == 0`) before widening the result to `double` (`0.0`).
- **Fix Applied (`GradeCalculator.java`):** Cast the numerator to `double` before division:
  ```java
  double ratio = (double) passedCount / totalStudents;
  ```
- **Verification After Fix:** `mvn clean package` rebuilt from scratch with `Tests run: 5, Failures: 0, Errors: 0, Skipped: 0`, and `App` printed `Pass Percentage : 75.00%`.

---

## 7. Stack Trace Analysis

### Captured Stack Trace
```text
java.lang.NumberFormatException: For input string: "EIGHTY"
	at java.base/java.lang.NumberFormatException.forInputString(NumberFormatException.java:67)
	at java.base/java.lang.Integer.parseInt(Integer.java:662)
	at java.base/java.lang.Integer.parseInt(Integer.java:778)
	at com.hcl.assignment4.StackTraceDemo.parseCsvRecord(StackTraceDemo.java:23)
	at com.hcl.assignment4.StackTraceDemo.loadFromCsvLines(StackTraceDemo.java:30)
	at com.hcl.assignment4.StackTraceDemo.captureSampleStackTrace(StackTraceDemo.java:41)
	at com.hcl.assignment4.App.main(App.java:32)
```

### Diagnosis
- **Exception Type:** `java.lang.NumberFormatException` (unchecked exception thrown when a non-numeric string is passed to `Integer.parseInt`).
- **Likely Source:** `StackTraceDemo.parseCsvRecord(StackTraceDemo.java:23)`, called from `loadFromCsvLines(StackTraceDemo.java:30)` when parsing the second CSV row (`"S105, Kabir Patel, EIGHTY"`). `parts[2].trim()` evaluates to `"EIGHTY"`, which is not a valid base-10 integer.
- **Next Debugging Step:** Set a line breakpoint at `StackTraceDemo.java:23` (or an exception breakpoint on `java.lang.NumberFormatException` in the IDE), inspect `rawLine` and `parts[2]`, and guard `Integer.parseInt(...)` with numeric validation (e.g., `StringUtils.isNumeric`) or a `try/catch (NumberFormatException)` block returning a clear domain validation message.

---

## 8. Output / Test Evidence
Full captured outputs for `mvn test` (failure before fix), `jdb` inspection, `mvn clean package` (`BUILD SUCCESS`, `5/5` tests passing, JAR packaged at `target/student-grade-analyzer-1.0.0.jar`), and `App` execution are recorded in [TEST_AND_DEBUG_OUTPUT.txt](TEST_AND_DEBUG_OUTPUT.txt).

---

## 9. Learning Reflection
Using Maven's standardized directory structure (`src/main/java`, `src/test/java`, `pom.xml`) makes builds, dependency resolution (`commons-lang3` and `junit-jupiter`), unit testing, and JAR packaging reproducible across IDEs and terminals. Pairing unit tests with debugger breakpoints and variable inspection reveals subtle runtime defects—such as integer division truncation—far faster than reading code statically, while reading stack traces from the first project frame (`StackTraceDemo.java:23`) pinpoints exact failure sites immediately.
