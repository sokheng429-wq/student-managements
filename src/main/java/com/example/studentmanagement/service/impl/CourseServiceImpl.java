package com.example.studentmanagement.service.impl;

import org.modelmapper.ModelMapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.example.studentmanagement.dto.CourseDTO;
import com.example.studentmanagement.model.Courses;
import com.example.studentmanagement.repository.CourseRepository;

import jakarta.persistence.EntityNotFoundException;

@Service
@Transactional
public class CourseServiceImpl implements CourseService {
	
	private static final Logger log = LoggerFactory.getLogger(CourseServiceImpl.class);
		
	private final CourseRepository courseRepository;
	private final ModelMapper mapper; 
	
	public CourseServiceImpl(CourseRepository courseRepository, ModelMapper mapper){
		this.courseRepository = courseRepository;
		this.mapper = mapper;
	}
			
	@Override
	public CourseDTO createCourse(CourseDTO courseDTO) {
		log.info("Creating course with code: {}", courseDTO.getCourseCode());
		Courses courses = mapper.map(courseDTO, Courses.class);
		courses.setActive(true); 
		Courses savedCourse = courseRepository.save(courses);
		return mapper.map(savedCourse, CourseDTO.class);
	}
	
	@Override
	public boolean existsByCourseCode(String code) {
		log.info("Checking if code exists: {}", code);
		return courseRepository.existsByCourseCodeIgnoreCase(code);
	}
	
	@Override
	public Page<CourseDTO> getCourses(int page, int size) {
		log.info("Fetching all courses (Active & Inactive) - Page: {}, Size: {}", page, size);
		Pageable pageable = PageRequest.of(page, size, Sort.by(Sort.Direction.DESC, "id"));
		
		// FIX: Use findAll(pageable) instead of findByActiveTrue(pageable)
		// This ensures courses set to "Off" stay visible in your list so you can edit them.
		return courseRepository.findAll(pageable)
				.map(course -> mapper.map(course, CourseDTO.class));
	}

	@Override
	public CourseDTO getCourseById(Long id) {
		log.info("Fetching course with ID: {}", id);
		Courses course = courseRepository.findById(id)
				.orElseThrow(() -> new EntityNotFoundException("Course not found with id: " + id));
		return mapper.map(course, CourseDTO.class);
	}

	@Override
	@Transactional
	public void updateCourse(Long id, CourseDTO courseDTO) {
	    log.info("Updating course with ID: {}", id);
	    Courses existingCourse = courseRepository.findById(id)
	            .orElseThrow(() -> new EntityNotFoundException("Course not found with id: " + id));
	    
	    existingCourse.setCourseName(courseDTO.getCourseName());
	    existingCourse.setCourseCode(courseDTO.getCourseCode());
	    existingCourse.setFee(courseDTO.getFee());
	    existingCourse.setDuration(courseDTO.getDuration());
	    existingCourse.setDescription(courseDTO.getDescription());

	    // Explicitly update the active status from the DTO
	    existingCourse.setActive(courseDTO.isActive()); 
	    
	    courseRepository.save(existingCourse);
	}

	@Override
	public void deleteCourse(Long id) {
		log.info("Soft deleting course with ID: {}", id);
		Courses course = courseRepository.findById(id)
				.orElseThrow(() -> new EntityNotFoundException("Course not found with id: " + id));
		
		course.setActive(false);
		courseRepository.save(course);
	}
}