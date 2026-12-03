package assignment3;

/**
 * Immutable student record for Assignment 3 (Git Fundamentals & Collaboration).
 */
public record Student(String id, String name, int marks) {

    public Student {
        if (id == null || id.isBlank()) {
            throw new IllegalArgumentException("Student ID must not be blank.");
        }
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Student name must not be blank.");
        }
        if (marks < 0 || marks > 100) {
            throw new IllegalArgumentException("Marks must be between 0 and 100: " + marks);
        }
    }
}
