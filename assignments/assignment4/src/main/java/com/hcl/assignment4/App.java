package com.hcl.assignment4;

import java.util.List;

/**
 * Entry point for the Assignment 4 Maven student grade analyzer application.
 */
public class App {

    public static void main(String[] args) {
        List<Student> students = List.of(
                new Student(" s101 ", "  Aarav   Sharma ", 88),
                new Student("s102", "Diya Nair", 45),
                new Student("s103", "Rohan Verma", 72),
                new Student("s104", "Meera Iyer", 95),
                new Student("s105", "Kabir Patel", 50),
                new Student("s106", "Sneha Reddy", 38),
                new Student("s107", "Vikram Singh", 64),
                new Student("s108", "Ananya Das", 91)
        );

        GradeCalculator calculator = new GradeCalculator(50);

        System.out.println("=== Assignment 4: Student Grade Analyzer (Maven) ===");
        System.out.println("Total Students  : " + students.size());
        System.out.println("Passed (>= 50)  : " + calculator.countPassed(students));
        System.out.printf("Pass Percentage : %.2f%%%n", calculator.calculatePassPercentage(students));
        System.out.println("Highest Mark    : " + calculator.findHighestMark(students));
        System.out.printf("Average Mark    : %.2f%n", calculator.calculateAverage(students));
        System.out.println();
        System.out.println("--- Captured Stack Trace Sample ---");
        System.out.print(StackTraceDemo.captureSampleStackTrace());
    }
}
