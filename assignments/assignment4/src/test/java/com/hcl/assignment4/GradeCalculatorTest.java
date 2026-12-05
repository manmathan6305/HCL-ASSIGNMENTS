package com.hcl.assignment4;

import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

class GradeCalculatorTest {

    private final List<Student> sampleStudents = List.of(
            new Student(" s101 ", "  Aarav   Sharma ", 88),
            new Student("s102", "Diya Nair", 45),
            new Student("s103", "Rohan Verma", 72),
            new Student("s104", "Meera Iyer", 95),
            new Student("s105", "Kabir Patel", 50),
            new Student("s106", "Sneha Reddy", 38),
            new Student("s107", "Vikram Singh", 64),
            new Student("s108", "Ananya Das", 91)
    );

    @Test
    void normalizesStudentIdAndNameUsingCommonsLang() {
        Student first = sampleStudents.get(0);
        assertEquals("S101", first.id());
        assertEquals("Aarav Sharma", first.name());
    }

    @Test
    void rejectsOutOfRangeMarks() {
        assertThrows(IllegalArgumentException.class, () -> new Student("S199", "Invalid", 105));
    }

    @Test
    void calculatesPassCountHighestAndAverage() {
        GradeCalculator calculator = new GradeCalculator(50);
        assertEquals(6, calculator.countPassed(sampleStudents));
        assertEquals(95, calculator.findHighestMark(sampleStudents));
        assertEquals(67.875, calculator.calculateAverage(sampleStudents), 0.001);
    }

    @Test
    void calculatesPassPercentageAccurately() {
        GradeCalculator calculator = new GradeCalculator(50);
        assertEquals(75.0, calculator.calculatePassPercentage(sampleStudents), 0.001);
    }

    @Test
    void throwsNumberFormatExceptionOnNonNumericCsvMarks() {
        assertThrows(NumberFormatException.class,
                () -> StackTraceDemo.parseCsvRecord("S105, Kabir Patel, EIGHTY"));

        String trace = StackTraceDemo.captureSampleStackTrace();
        assertTrue(trace.contains("NumberFormatException"));
        assertTrue(trace.contains("parseCsvRecord"));
    }
}
