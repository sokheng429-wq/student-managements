package com.example.studentmanagement.repository;

import com.example.studentmanagement.model.Enrollment;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface EnrollmentRepository extends JpaRepository<Enrollment, Long> {

    // Find all enrollments for a specific student
    List<Enrollment> findByStudentId(Long studentId);

    // Find all enrollments for a specific course
    List<Enrollment> findBySourseId(Long courseId);

    // Check if a student is already enrolled in a specific course (to prevent duplicates)
    boolean existsByStudentIdAndSourseId(Long studentId, Long courseId);

    // For pagination support in the UI
    Page<Enrollment> findAll(Pageable pageable);
}