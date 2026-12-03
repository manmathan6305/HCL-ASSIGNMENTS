package assignment3;

import java.util.List;

/**
 * Assignment 3: Student Record Application used to demonstrate
 * Git branching, merging, and merge conflict resolution.
 */
public class StudentRecordApp {

    private static final int PASS_MARK = 55;
    private static final int HONORS_MARK = 85;
    private static final String POLICY_NOTE = "Resolved Policy: Minimum passing score set to 55";

    public static void main(String[] args) {
        List<Student> students = List.of(
                new Student("S101", "Aarav Sharma", 88),
                new Student("S102", "Diya Nair", 45),
                new Student("S103", "Rohan Verma", 72),
                new Student("S104", "Meera Iyer", 95),
                new Student("S105", "Kabir Patel", 58),
                new Student("S106", "Sneha Reddy", 63)
        );

        System.out.println("=== Student Record Application ===");
        System.out.println(POLICY_NOTE);
        System.out.println("Total Students: " + students.size());

        long passedCount = students.stream()
                .filter(s -> s.marks() >= PASS_MARK)
                .count();
        System.out.println("Passed Students (>= " + PASS_MARK + "): " + passedCount);
        System.out.printf("Average Marks: %.2f%n", calculateAverage(students));

        System.out.println("Honors Roll (>= " + HONORS_MARK + "):");
        findHonorsStudents(students)
                .forEach(s -> System.out.printf(" - %s (%s): %d%n", s.id(), s.name(), s.marks()));
    }

    public static double calculateAverage(List<Student> students) {
        return students.stream()
                .mapToInt(Student::marks)
                .average()
                .orElse(0.0);
    }

    public static List<Student> findHonorsStudents(List<Student> students) {
        return students.stream()
                .filter(s -> s.marks() >= HONORS_MARK)
                .toList();
    }
}
