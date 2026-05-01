package com.example.studentmanagement.controller;

import com.example.studentmanagement.dto.StudentDTO;
// FIXED: Import the interface from the 'service' package, NOT 'service.impl'
import com.example.studentmanagement.service.impl.StudentService;

import jakarta.persistence.EntityNotFoundException;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/students")
public class StudentController {

    private final StudentService studentService;

    // Spring finds StudentServiceImpl because it is marked with @Service
    public StudentController(StudentService studentService) {
        this.studentService = studentService;
    }

    // 1. LIST ALL STUDENTS (Active and Inactive)
    @GetMapping("/list")
    public String listStudents(@RequestParam(defaultValue = "0") int page,
                               @RequestParam(defaultValue = "5") int size,
                               Model model) {
        Page<StudentDTO> students = studentService.getStudents(page, size);
        model.addAttribute("students", students);
        return "students";
    }

    // 2. SHOW CREATE FORM
    @GetMapping("/new")
    public String showCreateForm(Model model) {
        model.addAttribute("studentDto", new StudentDTO());
        return "add-student";
    }

    // 3. SAVE NEW STUDENT
    @PostMapping("/save")
    public String saveStudent(@Valid @ModelAttribute("studentDto") StudentDTO studentDTO,
                              BindingResult result, RedirectAttributes ra) {
        if (result.hasErrors()) {
            return "add-student";
        }
        
        if (studentService.existsByEmail(studentDTO.getEmail())) {
            result.rejectValue("email", null, "Email already in use");
            return "add-student";
        }

        studentService.createStudent(studentDTO);
        ra.addFlashAttribute("message", "Student saved successfully!");
        return "redirect:/students/list";
    }

    // 4. VIEW STUDENT DETAILS
    @GetMapping("/view/{id}")
    public String viewStudent(@PathVariable Long id, Model model, RedirectAttributes ra) {
        try {
            model.addAttribute("student", studentService.getStudentById(id));
            return "view-student";
        } catch (EntityNotFoundException e) {
            ra.addFlashAttribute("error", "Student not found");
            return "redirect:/students/list";
        }
    }

    // 5. SHOW EDIT FORM
    @GetMapping("/edit/{id}")
    public String showEditForm(@PathVariable Long id, Model model, RedirectAttributes ra) {
        try {
            model.addAttribute("studentDto", studentService.getStudentById(id));
            return "edit-student";
        } catch (EntityNotFoundException e) {
            ra.addFlashAttribute("error", "Student not found");
            return "redirect:/students/list";
        }
    }

    // 6. UPDATE EXISTING STUDENT
    @PostMapping("/update/{id}")
    public String updateStudent(@PathVariable Long id, 
                                @Valid @ModelAttribute("studentDto") StudentDTO dto,
                                BindingResult result, 
                                RedirectAttributes ra) {
        if (result.hasErrors()) {
            return "edit-student";
        }
        
        try {
            // Ensure the ID from the URL is set on the DTO
            dto.setId(id);
            studentService.updateStudent(id, dto);
            ra.addFlashAttribute("message", "Student updated successfully!");
        } catch (EntityNotFoundException e) {
            ra.addFlashAttribute("error", "Student not found");
        }
        return "redirect:/students/list";
    }

    // 7. SOFT DELETE (Deactivate)
    @GetMapping("/delete/{id}")
    public String deleteStudent(@PathVariable Long id, RedirectAttributes ra) {
        try {
            studentService.deleteStudent(id);
            ra.addFlashAttribute("message", "Student deactivated successfully.");
        } catch (EntityNotFoundException e) {
            ra.addFlashAttribute("error", "Student not found");
        }
        return "redirect:/students/list";
    }
}