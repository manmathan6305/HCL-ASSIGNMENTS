# Modern Java Assignments — One-Page Explanation

## Structure & Execution

Both assignments live separately under `assignments/assignment1/` and `assignments/assignment2/`, each defining an immutable Java `record Student(String id, String name, int marks)` with compact-constructor validation (`0 <= marks <= 100`, non-blank `id` and `name`) and a collection of 12 students via `List.of(...)`.

```powershell
# Compile both packages from inside assignments/
javac -d out assignment1/*.java assignment2/*.java

# Run independently
java -cp out assignment1.Assignment1
java -cp out assignment2.Assignment2
```

---

## 1. Functional Interfaces Used (`java.util.function`)

- **`Predicate<Student>` (`hasPassed`) — Assignment 1:**
  Represents a boolean-valued function (`boolean test(Student)`). `hasPassed` checks `student.marks() >= 50` and is passed into `Stream.filter(...)` to retain only passing students without mutating the source collection.
- **`Function<Student, String>` (`formatStudent`) — Assignment 1:**
  Represents a transformation (`R apply(T)`). `formatStudent` maps each passing `Student` record to an aligned summary string for reporting.
- **`Consumer<String>` (`printLine`) — Assignment 1:**
  Represents a side-effecting operation returning no value (`void accept(String)`). Implemented using the method reference `System.out::println`, it consumes each formatted string inside `Stream.forEach(...)`.
- **Implicit Functional Interfaces — Assignment 2:**
  `Student::marks` acts as a `ToIntFunction<Student>` in `Collectors.summarizingInt(...)`, `(Student s) -> s.marks() >= PASS_MARK` supplies a `Predicate<Student>` to `Collectors.filtering(...)`, and the merger lambda `(passed, summary) -> new ClassStatistics(...)` implements `BiFunction<Long, IntSummaryStatistics, ClassStatistics>` inside `Collectors.teeing(...)`.

---

## 2. Stream Operations & Modern Java (8–21) Features

- **Intermediate & Terminal Pipeline (`Assignment1`):**
  `students.stream().filter(hasPassed).map(formatStudent).forEach(printLine)` lazily evaluates elements in a single pass: `filter` drops non-matching records, `map` converts remaining records to strings, and `forEach` triggers execution.
- **Single-Pass Aggregation (`Assignment2.calculateStatistics`):**
  Rather than iterating the list three separate times, `Collectors.teeing(...)` (Java 12) splits a single `Stream<Student>` into two downstream collectors simultaneously:
  1. `Collectors.filtering(..., Collectors.counting())` (Java 9) counts students with `marks >= 50`.
  2. `Collectors.summarizingInt(Student::marks)` (Java 8) computes count, max (`highestMark`), and average (`averageMark`) in one traversal using `IntSummaryStatistics`.
  The merger combines both results into a `ClassStatistics` record.
- **Safe Search with `Optional<Student>` (`Assignment2.findStudentById`):**
  `students.stream().filter(...).findFirst()` returns `Optional<Student>`, explicitly modeling the possibility of no match. `formatLookupResult` chains `.map(...)` and `.orElse(...)` to render either the matched student or a fallback message without risking `NullPointerException`.
- **Text Blocks & Java 21 `switch` Expression (`Assignment2`):**
  `buildReport` uses a Java 15+ Text Block (`""" ... """`) paired with `.formatted(...)` and `Collectors.joining(...)` to build the multi-line grade table. `mapMarksToGrade` uses a Java 21 `switch` expression with guarded pattern matching (`case Integer m when m >= 90 -> "A+"`) to map scores cleanly without fall-through bugs.
