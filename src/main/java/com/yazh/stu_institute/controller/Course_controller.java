package com.yazh.stu_institute.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

import com.yazh.stu_institute.dto.Course_findByIdDto;
import com.yazh.stu_institute.dto.Course_insertDto;
import com.yazh.stu_institute.dto.Course_updateDto;
import com.yazh.stu_institute.model.Course_model;
import com.yazh.stu_institute.repository.CourseRepository;

import jakarta.validation.Valid;


@Controller
public class Course_controller {
	
	@Autowired
	private CourseRepository courseRepository;
	
	@GetMapping("/Course")
	public String Course(Model model) {
		model.addAttribute("insertDto", new Course_insertDto());
		return "Course";
	}
	
	@PostMapping("/insertCourse")
	public String insertCourse(Model model,
			@Valid @ModelAttribute("insertDto") Course_insertDto insertDto,
			BindingResult result) {
		
		if(result.hasErrors()) {
			return "Course";
		}
		String res= courseRepository.CourseInsert(insertDto.getCourse_id(),
				insertDto.getCourse_name(),
				insertDto.getCourse_duration(),
				insertDto.getCourse_fee());
		
		model.addAttribute("res", res);
		model.addAttribute("insertDto", new Course_insertDto());
		
		return "Course";
	}

	@GetMapping("/CourseEdit")
	public String CourseEdit(Model model) {
		model.addAttribute("updateDto", new Course_updateDto());
		model.addAttribute("findByIdDto", new Course_findByIdDto());
		return "CourseEdit";
	}
	
	@PostMapping("/getCourse")
	public String getCourse(Model model,
			@Valid @ModelAttribute("findByIdDto") Course_findByIdDto findByIdDto,
			BindingResult result) {
		model.addAttribute("updateDto", new Course_updateDto());
		
		if(result.hasErrors()) {
			return "CourseEdit";
		}
		
	Course_model course =  courseRepository.courseFindById(findByIdDto.getCourse_id());	
	if(course==null) {
		model.addAttribute("res", "This course is not found");
		model.addAttribute("updateDto", new Course_updateDto());
		return "CourseEdit";
	}
	
	Course_updateDto updateDto= new Course_updateDto();	
	updateDto.setCourse_id(course.getCourse_id());
	updateDto.setCourse_name(course.getCourse_name());
	updateDto.setCourse_duration(course.getCourse_duration());
	updateDto.setCourse_fee(course.getCourse_fee());
		
		model.addAttribute("updateDto", updateDto);
		model.addAttribute("res", "Fetch the data.");
		return "CourseEdit";
	}
	
	@PostMapping("/courseUpdate")
	public String courseUpdate(Model model,
			@Valid @ModelAttribute("updateDto") Course_updateDto updateDto ,
			BindingResult result) {
		model.addAttribute("findByIdDto", new Course_findByIdDto());
		
		if(result.hasErrors()) {
			model.addAttribute("res", "validation failed, fix the error below.");
			return "CourseEdit";
		}
		
		try {
		String result1=	courseRepository.CourseUpdate(updateDto);
		model.addAttribute("updateDto", updateDto);
		model.addAttribute("res", result1 );
		}
		catch(IllegalArgumentException e) {
			model.addAttribute("res", e.getMessage());
			return "CourseEdit";
		}
		model.addAttribute("updateDto", new Course_updateDto());
		return "CourseEdit";
	}
	
	@PostMapping("/courseDelete")
	public String courseDelete(Model model,
			@ModelAttribute("findByIdDto") Course_findByIdDto findByIdDto) {
		model.addAttribute("updateDto", new Course_updateDto());
		
		String result1= courseRepository.CourseDelete(findByIdDto.getCourse_id());
		model.addAttribute("res", result1);
		model.addAttribute("findByIdDto", findByIdDto);
		
		return "CourseEdit";
	}
	
	/* delete is not work, want to check */
}
