# HCL Assignments — Modern Java (8–21) & Git Collaboration

Java 21 assignments demonstrating functional interfaces, Stream pipelines, `Optional`, Text Blocks, records, guarded `switch` expressions, and Git branching, merging, conflict resolution, and remote collaboration.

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
    └── assignment3
        ├── .gitignore
        ├── CONFLICT_RESOLUTION.md
        ├── README.md
        ├── Student.java
        ├── StudentRecordApp.java
        └── WORKFLOW_OUTPUT.txt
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
- Configured a Java/Maven `.gitignore` (at repository root and `assignments/assignment3/.gitignore`) covering `target/`, `out/`, `*.class`, `*.jar`, IDE metadata, and OS files.
- Built `StudentRecordApp` (`Student` record + `StudentRecordApp`) on `main`, created feature branch `feature/honors-filter` to add average marks and honors-roll filtering (`marks >= 85`), committed, and merged via `--no-ff`.
- Created two divergent branches (`feature/grading-policy-a` and `feature/grading-policy-b`) modifying `PASS_MARK` and `POLICY_NOTE` to trigger a deliberate merge conflict, resolved it, and documented the process in [CONFLICT_RESOLUTION.md](assignments/assignment3/CONFLICT_RESOLUTION.md).
- Connected to remote `origin` (`https://github.com/manmathan6305/HCL-ASSIGNMENTS.git`) and recorded the full branch/merge commit graph, build output, and push/pull workflow in [WORKFLOW_OUTPUT.txt](assignments/assignment3/WORKFLOW_OUTPUT.txt).

### Submission Explanation
- See [assignments/EXPLANATION.md](assignments/EXPLANATION.md) for the one-page explanation of all functional interfaces and stream operations used (Assignments 1 & 2).
- See [assignments/assignment3/README.md](assignments/assignment3/README.md) and [assignments/assignment3/CONFLICT_RESOLUTION.md](assignments/assignment3/CONFLICT_RESOLUTION.md) for Assignment 3 Git workflow details.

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
```

## Sample Output

### Assignment 1
![Assignment 1 Output](assignments/assignment1/sample-output.jpg)

### Assignment 2
![Assignment 2 Output](assignments/assignment2/sample-output.png)

### Assignment 3

```text
=== Student Record Application ===
Resolved Policy: Minimum passing score set to 55
Total Students: 6
Passed Students (>= 55): 5
Average Marks: 70.17
Honors Roll (>= 85):
 - S101 (Aarav Sharma): 88
 - S104 (Meera Iyer): 95
```

See [assignments/assignment3/WORKFLOW_OUTPUT.txt](assignments/assignment3/WORKFLOW_OUTPUT.txt) for the full Git branch, merge, conflict resolution, and remote push/pull workflow output.
