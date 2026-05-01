package com.example.studentmanagement.service.impl;

import com.example.studentmanagement.dto.StudentDTO;
import com.example.studentmanagement.model.Students;
import com.example.studentmanagement.repository.StudentRepository;
import jakarta.persistence.EntityNotFoundException;
import org.modelmapper.ModelMapper;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
public class StudentServiceImpl implements StudentService {

    private final StudentRepository studentRepository;
    private final ModelMapper mapper;

    // Constructor Injection
    public StudentServiceImpl(StudentRepository studentRepository, ModelMapper mapper) {
        this.studentRepository = studentRepository;
        this.mapper = mapper;
    }

    @Override
    public StudentDTO createStudent(StudentDTO studentDTO) {
        Students student = mapper.map(studentDTO, Students.class);
        student.setActive(true); // Default to active
        Students savedStudent = studentRepository.save(student);
        return mapper.map(savedStudent, StudentDTO.class);
    }

 // Change this in StudentServiceImpl.java
    @Override
    @Transactional(readOnly = true)
    public Page<StudentDTO> getStudents(int page, int size) {
        Pageable pageable = PageRequest.of(page, size, Sort.by("id").descending());
        
        // CHANGE THIS LINE: Use findAll(pageable) so it shows both active and inactive students
        return studentRepository.findAll(pageable)
                .map(student -> mapper.map(student, StudentDTO.class));
    }

    @Override
    @Transactional(readOnly = true)
    public StudentDTO getStudentById(Long id) {
        Students student = studentRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Student not found with id: " + id));
        return mapper.map(student, StudentDTO.class);
    }

    @Override
    public void updateStudent(Long id, StudentDTO studentDTO) {
        Students existingStudent = studentRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Student not found"));

        // Update basic details
        existingStudent.setFirstName(studentDTO.getFirstName());
        existingStudent.setLastName(studentDTO.getLastName());
        existingStudent.setEmail(studentDTO.getEmail());
        existingStudent.setPhonenumber(studentDTO.getPhonenumber());
        existingStudent.setAddress(studentDTO.getAddress());

        // CRITICAL: Add this line to update the Active status from the dropdown
        existingStudent.setActive(studentDTO.isActive());

        studentRepository.save(existingStudent);
    }

    @Override
    public void deleteStudent(Long id) {
        // Check if student exists first
        if (!studentRepository.existsById(id)) {
            throw new EntityNotFoundException("Student not found with id: " + id);
        }
        
        // THIS LINE ACTUALLY REMOVES THEM FROM THE DATABASE
        studentRepository.deleteById(id);
    }

    @Override
    public boolean existsByEmail(String email) {
        return studentRepository.existsByEmailIgnoreCase(email);
    }
    
    
}