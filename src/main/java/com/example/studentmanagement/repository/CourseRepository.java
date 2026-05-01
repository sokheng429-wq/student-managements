package com.example.studentmanagement.repository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.example.studentmanagement.model.Courses;

@Repository
public interface CourseRepository extends JpaRepository<Courses, Long> {
	
    
    boolean existsByCourseCodeIgnoreCase(String courseCode);

   Page<Courses> findByActiveTrue(Pageable pageable);
   
   Page<Courses> findAll(Pageable pageable);
   
   
    
}