package com.example.studentmanagement.service.impl;

import org.springframework.data.domain.Page;
import com.example.studentmanagement.dto.CourseDTO;

public interface CourseService {

    // Create
    CourseDTO createCourse(CourseDTO courseDTO);

    // Read (List with Pagination)
    Page<CourseDTO> getCourses(int page, int size);

    // Read (Single record for View and Edit)
    CourseDTO getCourseById(Long id);

    // Update
    void updateCourse(Long id, CourseDTO courseDTO);

    // Delete
    void deleteCourse(Long id);

    // Validation
    boolean existsByCourseCode(String code);
}