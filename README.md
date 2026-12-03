# HCL Assignments — Modern Java (8–21)

Java 21 assignments demonstrating functional interfaces, Stream pipelines, `Optional`, Text Blocks, records, and guarded `switch` expressions.

## Project Structure

```text
.
├── README.md
└── assignments
    ├── EXPLANATION.md
    ├── assignment1
    │   ├── Assignment1.java
    │   ├── Student.java
    │   └── sample-output.jpg
    └── assignment2
        ├── Assignment2.java
        ├── Student.java
        └── sample-output.png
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

### Submission Explanation
- See [assignments/EXPLANATION.md](assignments/EXPLANATION.md) for the one-page explanation of all functional interfaces and stream operations used.

## How to Compile and Run

Run from the repository root (`HCL - ASSIGNMENTS`):

```powershell
# Compile both assignments
javac -d out assignments/assignment1/*.java assignments/assignment2/*.java

# Run Assignment 1
java -cp out assignment1.Assignment1

# Run Assignment 2
java -cp out assignment2.Assignment2
```

## Sample Output

### Assignment 1
![Assignment 1 Output](assignments/assignment1/sample-output.jpg)

### Assignment 2
![Assignment 2 Output](assignments/assignment2/sample-output.png)
