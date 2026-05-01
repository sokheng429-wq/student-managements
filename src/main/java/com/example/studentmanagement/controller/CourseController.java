package com.example.studentmanagement.controller;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.example.studentmanagement.dto.CourseDTO;
import com.example.studentmanagement.service.impl.CourseService;

import jakarta.validation.Valid;

@Controller
@RequestMapping("/courses")
public class CourseController {
	
	private static final Logger log = LoggerFactory.getLogger(CourseController.class);

	private final CourseService courseService;
	
	public CourseController(CourseService courseService){
		this.courseService = courseService;
	}
	
	// --- LIST & CREATE ---

	@GetMapping("/list")
	public String listCourses(@RequestParam(defaultValue = "0") int page,
			@RequestParam(defaultValue = "3") int size ,
			Model model) 
	{
		log.info("Get /courses/list - showing course list page.");
		Page<CourseDTO> courses = courseService.getCourses(page, size);
		model.addAttribute("courses", courses);
		return "courses";
	}

	@GetMapping("/new")
	public String showCreateCourse(Model model) {
		log.info("Get /courses/new - showing create course page.");
		model.addAttribute("courseDto", new CourseDTO());
		return "add-course";
	}
	
	@PostMapping("/save")
	public String createCourses(@Valid @ModelAttribute("courseDto") CourseDTO courseDTO,
			BindingResult bindingResult,
			Model model,
			RedirectAttributes redirectAttributes) {
		
		if(bindingResult.hasErrors()) {
			return "add-course";
		}
		
		if(courseService.existsByCourseCode(courseDTO.getCourseCode())){
			bindingResult.rejectValue("courseCode", null , "Code must be unique");
			return "add-course";
		}
		
		courseService.createCourse(courseDTO);
		redirectAttributes.addFlashAttribute("message", "Course created successfully!");
		return "redirect:/courses/list";
	}

	// --- VIEW, EDIT & DELETE ---

	@GetMapping("/view/{id}")
	public String viewCourse(@PathVariable("id") Long id, Model model) {
		log.info("Get /courses/view/{} - viewing details", id);
		CourseDTO course = courseService.getCourseById(id);
		model.addAttribute("course", course);
		return "view-course"; 
	}

	@GetMapping("/edit/{id}")
	public String showEditForm(@PathVariable("id") Long id, Model model) {
		log.info("Get /courses/edit/{} - showing edit form", id);
		CourseDTO courseDto = courseService.getCourseById(id);
		model.addAttribute("courseDto", courseDto);
		return "edit-course"; // You can also reuse "add-course" if the logic is similar
	}

	@PostMapping("/update/{id}")
	public String updateCourse(@PathVariable("id") Long id, 
                               @Valid @ModelAttribute("courseDto") CourseDTO courseDTO,
                               BindingResult bindingResult,
                               RedirectAttributes redirectAttributes) {
		log.info("Post /courses/update/{} - updating course", id);
		
		if(bindingResult.hasErrors()) {
			return "edit-course";
		}

		courseService.updateCourse(id, courseDTO);
		redirectAttributes.addFlashAttribute("message", "Course updated successfully!");
		return "redirect:/courses/list";
	}

	@GetMapping("/delete/{id}")
	public String deleteCourse(@PathVariable("id") Long id, RedirectAttributes redirectAttributes) {
		log.info("Get /courses/delete/{} - delete request", id);
		
		try {
			courseService.deleteCourse(id);
			redirectAttributes.addFlashAttribute("message", "Course deleted successfully!");
		} catch (Exception e) {
			log.error("Error deleting course: {}", e.getMessage());
			redirectAttributes.addFlashAttribute("error", "Cannot delete course: It may be assigned to students.");
		}
		
		return "redirect:/courses/list";
	}
}