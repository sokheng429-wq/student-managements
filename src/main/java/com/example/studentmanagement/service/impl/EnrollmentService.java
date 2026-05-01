package com.example.studentmanagement.service.impl;

import com.example.studentmanagement.dto.EnrollmentDTO;
import org.springframework.data.domain.Page;
import java.util.List;

public interface EnrollmentService {
    EnrollmentDTO enrollStudent(Long studentId, Long courseId);
    Page<EnrollmentDTO> getAllEnrollments(int page, int size);
    void deleteEnrollment(Long id);
    boolean isAlreadyEnrolled(Long studentId, Long courseId);
    List<EnrollmentDTO> getEnrollmentsByStudent(Long studentId);
    
    // ADD THIS LINE TO FIX THE RED ERROR
    EnrollmentDTO getEnrollmentById(Long id); 
    EnrollmentDTO updateEnrollment(Long id, Long studentId, Long courseId);
}