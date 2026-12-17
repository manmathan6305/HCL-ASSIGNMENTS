package com.hcl.assignment6.service;

import com.hcl.assignment6.dto.StudentPatchRequest;
import com.hcl.assignment6.dto.StudentRequest;
import com.hcl.assignment6.dto.StudentResponse;
import com.hcl.assignment6.entity.Student;
import com.hcl.assignment6.exception.DuplicateResourceException;
import com.hcl.assignment6.exception.ResourceNotFoundException;
import com.hcl.assignment6.repository.StudentRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * Service implementation encapsulating business rules, uniqueness validation, and Entity-DTO mapping.
 */
@Service
@Transactional(readOnly = true)
public class StudentServiceImpl implements StudentService {

    private final StudentRepository studentRepository;

    public StudentServiceImpl(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }

    @Override
    public List<StudentResponse> getAllStudents(String department) {
        List<Student> students = (department != null && !department.isBlank())
                ? studentRepository.findByDepartmentIgnoreCase(department.trim())
                : studentRepository.findAll();

        return students.stream()
                .map(this::toResponse)
                .toList();
    }

    @Override
    public StudentResponse getStudentById(Long id) {
        return toResponse(findEntityById(id));
    }

    @Override
    @Transactional
    public StudentResponse createStudent(StudentRequest request) {
        String rollCode = request.rollCode().trim().toUpperCase();
        String email = request.email().trim().toLowerCase();

        ensureUniqueForCreate(rollCode, email);

        Student entity = new Student(
                rollCode,
                request.fullName().trim(),
                email,
                request.department().trim().toUpperCase(),
                request.marks(),
                request.gpa()
        );
        return toResponse(studentRepository.save(entity));
    }

    @Override
    @Transactional
    public StudentResponse updateStudent(Long id, StudentRequest request) {
        Student existing = findEntityById(id);

        String rollCode = request.rollCode().trim().toUpperCase();
        String email = request.email().trim().toLowerCase();
        ensureUniqueForUpdate(id, rollCode, email);

        existing.setRollCode(rollCode);
        existing.setFullName(request.fullName().trim());
        existing.setEmail(email);
        existing.setDepartment(request.department().trim().toUpperCase());
        existing.setMarks(request.marks());
        existing.setGpa(request.gpa());

        return toResponse(studentRepository.save(existing));
    }

    @Override
    @Transactional
    public StudentResponse patchStudent(Long id, StudentPatchRequest request) {
        Student existing = findEntityById(id);

        String targetRollCode = request.rollCode() != null
                ? request.rollCode().trim().toUpperCase()
                : existing.getRollCode();
        String targetEmail = request.email() != null
                ? request.email().trim().toLowerCase()
                : existing.getEmail();

        ensureUniqueForUpdate(id, targetRollCode, targetEmail);

        existing.setRollCode(targetRollCode);
        existing.setEmail(targetEmail);

        if (request.fullName() != null) {
            existing.setFullName(request.fullName().trim());
        }
        if (request.department() != null) {
            existing.setDepartment(request.department().trim().toUpperCase());
        }
        if (request.marks() != null) {
            existing.setMarks(request.marks());
        }
        if (request.gpa() != null) {
            existing.setGpa(request.gpa());
        }

        return toResponse(studentRepository.save(existing));
    }

    @Override
    @Transactional
    public void deleteStudent(Long id) {
        Student existing = findEntityById(id);
        studentRepository.delete(existing);
    }

    private Student findEntityById(Long id) {
        return studentRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Student not found with id: " + id));
    }

    private void ensureUniqueForCreate(String rollCode, String email) {
        if (studentRepository.existsByRollCodeIgnoreCase(rollCode)) {
            throw new DuplicateResourceException("Student already exists with rollCode: " + rollCode);
        }
        if (studentRepository.existsByEmailIgnoreCase(email)) {
            throw new DuplicateResourceException("Student already exists with email: " + email);
        }
    }

    private void ensureUniqueForUpdate(Long id, String rollCode, String email) {
        if (studentRepository.existsByRollCodeIgnoreCaseAndIdNot(rollCode, id)) {
            throw new DuplicateResourceException("Another student already uses rollCode: " + rollCode);
        }
        if (studentRepository.existsByEmailIgnoreCaseAndIdNot(email, id)) {
            throw new DuplicateResourceException("Another student already uses email: " + email);
        }
    }

    private StudentResponse toResponse(Student student) {
        return new StudentResponse(
                student.getId(),
                student.getRollCode(),
                student.getFullName(),
                student.getEmail(),
                student.getDepartment(),
                student.getMarks(),
                student.getGpa(),
                mapMarksToGrade(student.getMarks())
        );
    }

    private String mapMarksToGrade(int marks) {
        return switch (Integer.valueOf(marks)) {
            case Integer m when m >= 90 -> "A+";
            case Integer m when m >= 80 -> "A";
            case Integer m when m >= 70 -> "B";
            case Integer m when m >= 60 -> "C";
            case Integer m when m >= 50 -> "D";
            default -> "F";
        };
    }
}
