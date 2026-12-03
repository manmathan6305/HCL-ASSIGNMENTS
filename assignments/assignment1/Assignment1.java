package assignment1;

import java.util.List;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;

public class Assignment1 {

    private static final int PASS_MARK = 50;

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

        Predicate<Student> hasPassed = student -> student.marks() >= PASS_MARK;

        Function<Student, String> formatStudent = student -> String.format(
                "ID: %-5s | Name: %-16s | Marks: %3d | Status: PASS",
                student.id(),
                student.name(),
                student.marks()
        );

        Consumer<String> printLine = System.out::println;

        System.out.println("=== Assignment 1: Students Scoring 50 or Above ===");
        System.out.println("Total students in collection: " + students.size());
        System.out.println("--------------------------------------------------------");

        students.stream()
                .filter(hasPassed)
                .map(formatStudent)
                .forEach(printLine);
    }
}
