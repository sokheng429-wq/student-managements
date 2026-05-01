package com.example.studentmanagement.repository;

import java.util.Optional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.studentmanagement.model.Students;

@Repository
public interface StudentRepository extends JpaRepository<Students, Long> {

    // Check if an email already exists (for unique validation)
    boolean existsByEmailIgnoreCase(String email);

    // Find student by email
    Optional<Students> findByEmail(String email);

    // For pagination: Find all active students
    Page<Students> findByActiveTrue(Pageable pageable);

    // For pagination: Find all students (both active and inactive)
    Page<Students> findAll(Pageable pageable);
}