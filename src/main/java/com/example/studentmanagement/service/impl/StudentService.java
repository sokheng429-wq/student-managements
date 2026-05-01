package com.example.studentmanagement.service.impl;


import com.example.studentmanagement.dto.StudentDTO;
import org.springframework.data.domain.Page;

public interface StudentService {
    StudentDTO createStudent(StudentDTO studentDTO);
    Page<StudentDTO> getStudents(int page, int size);
    StudentDTO getStudentById(Long id);
    void updateStudent(Long id, StudentDTO studentDTO);
    void deleteStudent(Long id);
    boolean existsByEmail(String email);
}