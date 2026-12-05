package com.hcl.assignment4;

import java.io.PrintWriter;
import java.io.StringWriter;
import java.util.ArrayList;
import java.util.List;

/**
 * Demonstrates capturing and inspecting a multi-frame stack trace caused by malformed input.
 */
public class StackTraceDemo {

    private StackTraceDemo() {
    }

    public static Student parseCsvRecord(String rawLine) {
        String[] parts = rawLine.split(",");
        if (parts.length != 3) {
            throw new IllegalArgumentException("Expected 3 CSV fields (id,name,marks) in: " + rawLine);
        }
        String id = parts[0];
        String name = parts[1];
        int marks = Integer.parseInt(parts[2].trim());
        return new Student(id, name, marks);
    }

    public static List<Student> loadFromCsvLines(List<String> lines) {
        List<Student> roster = new ArrayList<>();
        for (String line : lines) {
            roster.add(parseCsvRecord(line));
        }
        return roster;
    }

    public static String captureSampleStackTrace() {
        List<String> sampleInput = List.of(
                "S101, Aarav Sharma, 88",
                "S105, Kabir Patel, EIGHTY"
        );
        try {
            loadFromCsvLines(sampleInput);
            return "No exception occurred.";
        } catch (RuntimeException ex) {
            StringWriter buffer = new StringWriter();
            ex.printStackTrace(new PrintWriter(buffer));
            return buffer.toString();
        }
    }
}
