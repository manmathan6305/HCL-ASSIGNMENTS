package com.hcl.assignment6.repository;

import com.hcl.assignment6.entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

/**
 * Spring Data JPA repository for Student persistence and lookup queries.
 */
public interface StudentRepository extends JpaRepository<Student, Long> {

    List<Student> findByDepartmentIgnoreCase(String department);

    Optional<Student> findByRollCodeIgnoreCase(String rollCode);

    boolean existsByRollCodeIgnoreCase(String rollCode);

    boolean existsByEmailIgnoreCase(String email);

    boolean existsByRollCodeIgnoreCaseAndIdNot(String rollCode, Long id);

    boolean existsByEmailIgnoreCaseAndIdNot(String email, Long id);
}
