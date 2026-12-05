package com.hcl.assignment4;

import java.util.List;

/**
 * Computes pass counts, pass percentages, highest mark, and average marks for a student roster.
 */
public class GradeCalculator {

    private final int passMark;

    public GradeCalculator(int passMark) {
        this.passMark = passMark;
    }

    public long countPassed(List<Student> students) {
        if (students == null || students.isEmpty()) {
            return 0;
        }
        return students.stream()
                .filter(student -> student.marks() >= passMark)
                .count();
    }

    public int findHighestMark(List<Student> students) {
        if (students == null || students.isEmpty()) {
            return 0;
        }
        return students.stream()
                .mapToInt(Student::marks)
                .max()
                .orElse(0);
    }

    public double calculateAverage(List<Student> students) {
        if (students == null || students.isEmpty()) {
            return 0.0;
        }
        return students.stream()
                .mapToInt(Student::marks)
                .average()
                .orElse(0.0);
    }

    /**
     * Calculates pass percentage across the student roster.
     */
    public double calculatePassPercentage(List<Student> students) {
        if (students == null || students.isEmpty()) {
            return 0.0;
        }
        int totalStudents = students.size();
        int passedCount = (int) countPassed(students);
        double ratio = (double) passedCount / totalStudents;
        double percentage = ratio * 100.0;
        return percentage;
    }
}
