package com.example.studentmanagement.dto;

import java.math.BigDecimal;
import java.time.LocalDateTime; // Added for consistency
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;

public class CourseDTO {
    
    private Long id;
   
    @NotBlank(message = "Course name is required.")
    @Size(max = 150, message = "Max of 150 characters allowed")
    private String courseName;
    
    @NotBlank(message = "Course code is required.")
    private String courseCode;

    @NotBlank(message = "Course duration is required.")
    private String duration;
  
    @NotNull(message = "Course fee is required.")
    @Positive(message = "Fee must be greater than zero")
    private BigDecimal fee;
    
    @Size(max = 500, message = "Max of 500 characters allowed")
    private String description;
    
    // FIX 1: Set default to true so new courses start as "On"
    private boolean active = true;

    // FIX 2: Added createdAt to match your Entity so you can show the date in the UI
    private LocalDateTime createdAt;

    public CourseDTO() {
    }

    // --- GETTERS AND SETTERS ---

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getCourseName() { return courseName; }
    public void setCourseName(String courseName) { this.courseName = courseName; }

    public String getCourseCode() { return courseCode; }
    public void setCourseCode(String courseCode) { this.courseCode = courseCode; }

    public String getDuration() { return duration; }
    public void setDuration(String duration) { this.duration = duration; }

    public BigDecimal getFee() { return fee; }
    public void setFee(BigDecimal fee) { this.fee = fee; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public boolean isActive() { return active; }
    public void setActive(boolean active) { this.active = active; }

    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }
}