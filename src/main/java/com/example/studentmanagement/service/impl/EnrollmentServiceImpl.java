package com.example.studentmanagement.service.impl;

import com.example.studentmanagement.dto.EnrollmentDTO;
import com.example.studentmanagement.model.Enrollment;
import com.example.studentmanagement.model.Students;
import com.example.studentmanagement.model.Courses;
import com.example.studentmanagement.repository.EnrollmentRepository;
import com.example.studentmanagement.repository.StudentRepository;
import com.example.studentmanagement.repository.CourseRepository;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@Transactional
public class EnrollmentServiceImpl implements EnrollmentService {

    private final EnrollmentRepository enrollmentRepository;
    private final StudentRepository studentRepository;
    private final CourseRepository courseRepository;

    public EnrollmentServiceImpl(EnrollmentRepository enrollmentRepository, 
                                 StudentRepository studentRepository, 
                                 CourseRepository courseRepository) {
        this.enrollmentRepository = enrollmentRepository;
        this.studentRepository = studentRepository;
        this.courseRepository = courseRepository;
    }

    @Override
    @Transactional(readOnly = true)
    public boolean isAlreadyEnrolled(Long studentId, Long courseId) {
        return enrollmentRepository.existsByStudentIdAndSourseId(studentId, courseId);
    }

    @Override
    @Transactional(readOnly = true)
    public Page<EnrollmentDTO> getAllEnrollments(int page, int size) {
        return enrollmentRepository.findAll(PageRequest.of(page, size))
                .map(this::convertToDto);
    }

    @Override
    public void deleteEnrollment(Long id) {
        if (!enrollmentRepository.existsById(id)) {
            throw new EntityNotFoundException("Enrollment not found");
        }
        enrollmentRepository.deleteById(id);
    }

    @Override
    @Transactional(readOnly = true)
    public List<EnrollmentDTO> getEnrollmentsByStudent(Long studentId) {
        return enrollmentRepository.findByStudentId(studentId).stream()
                .map(this::convertToDto)
                .collect(Collectors.toList());
    }

    
    @Override
    @Transactional(readOnly = true)
    public EnrollmentDTO getEnrollmentById(Long id) {
        Enrollment enrollment = enrollmentRepository.findById(id)
                .orElseThrow(() -> new jakarta.persistence.EntityNotFoundException("Enrollment not found"));
        return convertToDto(enrollment);
    }
    
    private EnrollmentDTO convertToDto(Enrollment enrollment) {
        EnrollmentDTO dto = new EnrollmentDTO();
        dto.setId(enrollment.getId());
        
        dto.setStudentId(enrollment.getStudent().getId());
        dto.setStudentName(enrollment.getStudent().getFirstName() + " " + enrollment.getStudent().getLastName());
        
        dto.setCourseId(enrollment.getSourse().getId());
        dto.setCourseName(enrollment.getSourse().getCourseName());
        dto.setCourseFee(enrollment.getSourse().getFee()); 
        
        dto.setEnrolledDate(enrollment.getEnrolledDate());
        
        // NEW: Map the paid boolean to the DTO
        dto.setPaid(enrollment.isPaid()); 
        
        return dto;
    }
    
    @Override
    @Transactional
    public EnrollmentDTO updateEnrollment(Long id, Long studentId, Long courseId) {
        // 1. Find the existing enrollment record
        Enrollment enrollment = enrollmentRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Enrollment not found"));

        // 2. Find the new student and course entities
        Students student = studentRepository.findById(studentId)
                .orElseThrow(() -> new EntityNotFoundException("Student not found"));
        Courses course = courseRepository.findById(courseId)
                .orElseThrow(() -> new EntityNotFoundException("Course not found"));

        // 3. Update the existing entity's fields
        enrollment.setStudent(student);
        enrollment.setSourse(course); // Matching your 'sourse' field name

        // 4. Save (Hibernate performs an UPDATE because the object has an ID)
        Enrollment updated = enrollmentRepository.save(enrollment);
        return convertToDto(updated);
    }
    @Override
    public EnrollmentDTO enrollStudent(Long studentId, Long courseId) {
        if (isAlreadyEnrolled(studentId, courseId)) {
            throw new RuntimeException("Student is already enrolled in this course!");
        }

        Students student = studentRepository.findById(studentId)
                .orElseThrow(() -> new EntityNotFoundException("Student not found"));
        Courses course = courseRepository.findById(courseId)
                .orElseThrow(() -> new EntityNotFoundException("Course not found"));

        Enrollment enrollment = new Enrollment();
        enrollment.setStudent(student);
        enrollment.setSourse(course);
        // Set default status for new enrollments
        enrollment.setPaid(false); 

        Enrollment saved = enrollmentRepository.save(enrollment);
        return convertToDto(saved);
    }
    
    
}