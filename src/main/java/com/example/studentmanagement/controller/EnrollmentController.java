package com.example.studentmanagement.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.example.studentmanagement.dto.EnrollmentDTO;
import com.example.studentmanagement.service.impl.CourseService;

//CHANGE THESE: Remove ".impl" from the end

import com.example.studentmanagement.service.impl.EnrollmentService;
// FIXED IMPORTS: Points to the interfaces, not the implementations
import com.example.studentmanagement.service.impl.StudentService;


@Controller
@RequestMapping("/Enroll") 
public class EnrollmentController {
    
	@Autowired
    private final EnrollmentService enrollmentService;
    private final StudentService studentService;
    private final CourseService courseService;

    public EnrollmentController(EnrollmentService enrollmentService, 
                                StudentService studentService, 
                                CourseService courseService) {
        this.enrollmentService = enrollmentService;
        this.studentService = studentService;
        this.courseService = courseService;
    }

    // 1. Show the Enrollment Form (enroll-course.html)
    @GetMapping
    public String showEnrollmentForm(Model model) {
        // Fetch students and courses for the dropdowns and selection table
        // We use a large size (100) to ensure we see all available options
        model.addAttribute("students", studentService.getStudents(0, 100).getContent());
        model.addAttribute("courses", courseService.getCourses(0, 100).getContent());
        return "enroll-course"; 
    }

    // 2. Process Enrollment
    @PostMapping("/save")
    public String saveEnrollment(@RequestParam Long studentId, 
                                 @RequestParam Long courseId, 
                                 RedirectAttributes ra) {
        try {
            enrollmentService.enrollStudent(studentId, courseId);
            ra.addFlashAttribute("message", "Student enrolled successfully!");
            
            // REDIRECT TO THE LIST VIEW
            return "redirect:/Enroll/list"; 
            
        } catch (Exception e) {
            ra.addFlashAttribute("error", "Enrollment failed: " + e.getMessage());
            return "redirect:/Enroll"; // Go back to form if it fails
        }
    }
    
    // 3. List All Enrollments (enrolled-students.html)
    @GetMapping("/list")
    public String listEnrollments(@RequestParam(defaultValue = "0") int page, Model model) {
        Page<EnrollmentDTO> enrollments = enrollmentService.getAllEnrollments(page, 10);
        model.addAttribute("enrollments", enrollments);
        return "enrolled-students"; 
    }

    // 4. Delete Enrollment
    @GetMapping("/delete/{id}")
    public String cancelEnrollment(@PathVariable Long id, RedirectAttributes ra) {
        try {
            enrollmentService.deleteEnrollment(id);
            ra.addFlashAttribute("message", "Enrollment record deleted successfully.");
        } catch (Exception e) {
            ra.addFlashAttribute("error", "Could not delete enrollment: " + e.getMessage());
        }
        return "redirect:/Enroll/list";
    }
    
 // In EnrollmentController.java

 // Handles the View button
    @GetMapping("/view/{id}") 
    public String viewEnrollment(@PathVariable("id") Long id, Model model) {
        EnrollmentDTO dto = enrollmentService.getEnrollmentById(id);
        model.addAttribute("enrollment", dto);
        return "enrollment-details"; 
    }

 // 1. Show the Edit Form
    @GetMapping("/edit/{id}")
    public String showEditForm(@PathVariable Long id, Model model) {
        EnrollmentDTO enrollment = enrollmentService.getEnrollmentById(id);
        
        model.addAttribute("enrollment", enrollment);
        // Load lists so the user can change the student or course if needed
        model.addAttribute("students", studentService.getStudents(0, 100).getContent());
        model.addAttribute("courses", courseService.getCourses(0, 100).getContent());
        
        return "enroll-edit"; // This refers to enroll-edit.html
    }

    // 2. Process the Update
    @PostMapping("/update")
    public String updateEnrollment(@ModelAttribute("enrollment") EnrollmentDTO enrollmentDTO, 
                                   @RequestParam Long studentId,
                                   @RequestParam Long courseId,
                                   RedirectAttributes ra) {
        try {
            // Use the ID from the DTO to update the specific record
            enrollmentService.updateEnrollment(enrollmentDTO.getId(), studentId, courseId);
            ra.addFlashAttribute("message", "Enrollment updated successfully!");
        } catch (Exception e) {
            ra.addFlashAttribute("error", "Update failed: " + e.getMessage());
        }
        return "redirect:/Enroll/list";
    }

    
}