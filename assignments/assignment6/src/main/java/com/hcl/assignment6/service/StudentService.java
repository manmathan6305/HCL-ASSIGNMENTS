package com.hcl.assignment6.service;

import com.hcl.assignment6.dto.StudentPatchRequest;
import com.hcl.assignment6.dto.StudentRequest;
import com.hcl.assignment6.dto.StudentResponse;

import java.util.List;

/**
 * Business service contract for managing student records.
 */
public interface StudentService {

    List<StudentResponse> getAllStudents(String department);

    StudentResponse getStudentById(Long id);

    StudentResponse createStudent(StudentRequest request);

    StudentResponse updateStudent(Long id, StudentRequest request);

    StudentResponse patchStudent(Long id, StudentPatchRequest request);

    void deleteStudent(Long id);
}
