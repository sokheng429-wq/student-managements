package com.example.studentmanagement.dto;

import java.math.BigDecimal; // Import for the fee
import java.time.LocalDateTime;

public class EnrollmentDTO {
    private Long id;
    
    // Student Info
    private Long studentId;
    private String studentName; 
    
    // Course Info
    private Long courseId;
    private String courseName;
    private BigDecimal courseFee; // Added this for the UI
    
    private LocalDateTime enrolledDate;
    
    private boolean paid;

    public boolean isPaid() { return paid; }
    public void setPaid(boolean paid) { this.paid = paid; }

    // Standard Getters and Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    
    public Long getStudentId() { return studentId; }
    public void setStudentId(Long studentId) { this.studentId = studentId; }
    
    public String getStudentName() { return studentName; }
    public void setStudentName(String studentName) { this.studentName = studentName; }
    
    public Long getCourseId() { return courseId; }
    public void setCourseId(Long courseId) { this.courseId = courseId; }
    
    public String getCourseName() { return courseName; }
    public void setCourseName(String courseName) { this.courseName = courseName; }

    public BigDecimal getCourseFee() { return courseFee; }
    public void setCourseFee(BigDecimal courseFee) { this.courseFee = courseFee; }
    
    public LocalDateTime getEnrolledDate() { return enrolledDate; }
    public void setEnrolledDate(LocalDateTime enrolledDate) { this.enrolledDate = enrolledDate; }
}