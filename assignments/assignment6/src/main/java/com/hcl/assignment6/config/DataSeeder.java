package com.hcl.assignment6.config;

import com.hcl.assignment6.entity.Student;
import com.hcl.assignment6.repository.StudentRepository;
import jakarta.annotation.PostConstruct;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.util.List;

/**
 * Seeds initial student records during application startup before the HTTP server accepts requests.
 */
@Component
public class DataSeeder {

    private final StudentRepository studentRepository;

    public DataSeeder(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }

    @PostConstruct
    public void seedStudents() {
        if (studentRepository.count() > 0) {
            return;
        }
        studentRepository.saveAll(List.of(
                new Student("S101", "Aarav Sharma", "aarav.sharma@hcluniv.edu", "CSE", 88, new BigDecimal("8.80")),
                new Student("S102", "Diya Nair", "diya.nair@hcluniv.edu", "ECE", 64, new BigDecimal("6.40")),
                new Student("S103", "Rohan Verma", "rohan.verma@hcluniv.edu", "CSE", 76, new BigDecimal("7.60")),
                new Student("S104", "Meera Iyer", "meera.iyer@hcluniv.edu", "IT", 95, new BigDecimal("9.50")),
                new Student("S105", "Ananya Das", "ananya.das@hcluniv.edu", "CSE", 91, new BigDecimal("9.10"))
        ));
    }
}
