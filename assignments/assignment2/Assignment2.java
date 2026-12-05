package assignment2;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

/**
 * Assignment 2 - Modern Java (8-21):
 * Demonstrates Stream pipelines, Optional lookups, Text Block reporting,
 * and Java 21 guarded switch expressions for student grade analysis.
 */
public class Assignment2 {

    private static final int PASS_MARK = 50;

    /**
     * Aggregated statistics produced by a single-pass Stream pipeline.
     */
    public record ClassStatistics(long totalStudents, long passedCount, int highestMark, double averageMark) {
    }

    public static void main(String[] args) {
        List<Student> students = List.of(
                new Student("S101", "Aarav Sharma", 88),
                new Student("S102", "Diya Nair", 45),
                new Student("S103", "Rohan Verma", 72),
                new Student("S104", "Meera Iyer", 95),
                new Student("S105", "Kabir Patel", 50),
                new Student("S106", "Sneha Reddy", 38),
                new Student("S107", "Vikram Singh", 64),
                new Student("S108", "Ananya Das", 91),
                new Student("S109", "Arjun Mehta", 49),
                new Student("S110", "Priya Kulkarni", 77),
                new Student("S111", "Devansh Joshi", 58),
                new Student("S112", "Neha Gupta", 82)
        );

        String report = buildReport(students, "S104", "S999");
        System.out.println(report);
    }

    /**
     * Single-pass Stream pipeline using Collectors.teeing (Java 12),
     * Collectors.filtering (Java 9), and Collectors.summarizingInt (Java 8).
     */
    public static ClassStatistics calculateStatistics(List<Student> students) {
        return students.stream()
                .collect(Collectors.teeing(
                        Collectors.filtering((Student s) -> s.marks() >= PASS_MARK, Collectors.counting()),
                        Collectors.summarizingInt(Student::marks),
                        (passed, summary) -> new ClassStatistics(
                                summary.getCount(),
                                passed,
                                summary.getCount() > 0 ? summary.getMax() : 0,
                                summary.getAverage()
                        )
                ));
    }

    /**
     * Safely searches for a student by ID using Optional.
     */
    public static Optional<Student> findStudentById(List<Student> students, String studentId) {
        if (studentId == null || studentId.isBlank()) {
            return Optional.empty();
        }
        return students.stream()
                .filter(student -> student.id().equalsIgnoreCase(studentId))
                .findFirst();
    }

    /**
     * Maps marks (0-100) to letter grades using a Java 21 guarded switch expression.
     */
    public static String mapMarksToGrade(int marks) {
        return switch (Integer.valueOf(marks)) {
            case Integer m when m >= 90 -> "A+";
            case Integer m when m >= 80 -> "A";
            case Integer m when m >= 70 -> "B";
            case Integer m when m >= 60 -> "C";
            case Integer m when m >= 50 -> "D";
            case Integer m when m >= 0  -> "F";
            default -> throw new IllegalArgumentException("Marks must be between 0 and 100: " + marks);
        };
    }

    private static String formatLookupResult(Optional<Student> result, String queryId) {
        return result
                .map(s -> "Found -> %s (%s) | Marks: %d | Grade: %s"
                        .formatted(s.id(), s.name(), s.marks(), mapMarksToGrade(s.marks())))
                .orElse("Not Found -> No student matches ID '%s'.".formatted(queryId));
    }

    /**
     * Builds the full formatted report using Java 15+ Text Blocks.
     */
    public static String buildReport(List<Student> students, String existingId, String missingId) {
        ClassStatistics stats = calculateStatistics(students);

        String studentRows = students.stream()
                .map(s -> "| %-5s | %-16s | %5d | %-5s | %-6s |".formatted(
                        s.id(),
                        s.name(),
                        s.marks(),
                        mapMarksToGrade(s.marks()),
                        s.marks() >= PASS_MARK ? "PASS" : "FAIL"
                ))
                .collect(Collectors.joining(System.lineSeparator()));

        String foundLookup = formatLookupResult(findStudentById(students, existingId), existingId);
        String missingLookup = formatLookupResult(findStudentById(students, missingId), missingId);

        double passRate = stats.totalStudents() > 0
                ? (stats.passedCount() * 100.0) / stats.totalStudents()
                : 0.0;

        return """
                =====================================================
                       ASSIGNMENT 2 - STUDENT PERFORMANCE REPORT
                =====================================================
                Total Students   : %d
                Passed (>= %d)   : %d (%.1f%%)
                Highest Mark     : %d
                Average Mark     : %.2f

                --- Student Grade Sheet -----------------------------
                | ID    | Name             | Marks | Grade | Status |
                |-------|------------------|-------|-------|--------|
                %s

                --- Optional Student Search Results -----------------
                Search [%s] : %s
                Search [%s] : %s
                =====================================================
                """.formatted(
                stats.totalStudents(),
                PASS_MARK,
                stats.passedCount(),
                passRate,
                stats.highestMark(),
                stats.averageMark(),
                studentRows,
                existingId,
                foundLookup,
                missingId,
                missingLookup
        );
    }
}
