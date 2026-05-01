package com.example.studentmanagement.controller;

import com.example.studentmanagement.service.impl.CourseService;
import com.example.studentmanagement.service.impl.EnrollmentService;
import com.example.studentmanagement.service.impl.StudentService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class DashboardController {

    private final StudentService studentService;
    private final CourseService courseService;
    private final EnrollmentService enrollmentService;

    // Constructor injection for your services
    public DashboardController(StudentService studentService, 
                               CourseService courseService, 
                               EnrollmentService enrollmentService) {
        this.studentService = studentService;
        this.courseService = courseService;
        this.enrollmentService = enrollmentService;
    }

    @GetMapping("/dashboard")
    public String dashboard(Model model) {
        // 1. Fetch total counts for the top stats cards
        model.addAttribute("totalStudents", studentService.getStudents(0, 1).getTotalElements());
        model.addAttribute("totalCourses", courseService.getCourses(0, 1).getTotalElements());
        model.addAttribute("totalEnrolls", enrollmentService.getAllEnrollments(0, 1).getTotalElements());

        // 2. Fetch the 5 most recent registrations for the dashboard table
        // We use page 0 and size 5 to get the latest entries
        model.addAttribute("recentEnrollments", enrollmentService.getAllEnrollments(0, 5).getContent());

        return "dashboard";
    }
}