package com.yazh.stu_institute.controller;

import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

import com.yazh.stu_institute.dto.Student_findByIdDto;
import com.yazh.stu_institute.dto.Student_insertDto;
import com.yazh.stu_institute.dto.Student_loginDto;
import com.yazh.stu_institute.model.Course_model;
import com.yazh.stu_institute.model.Student_model;
import com.yazh.stu_institute.repository.CourseRepository;
import com.yazh.stu_institute.repository.StudentRepository;

import PS.AES;
import jakarta.validation.Valid;

@Controller
public class Student_controller {
	
	@Autowired
	private StudentRepository studentRepository;
	
	@Autowired
	private CourseRepository courseRepository;
	
	@GetMapping("/StuSignup")
	public String StuSignup(Model model) {
		
		List<Student_model> students= studentRepository.studentAll();
		List<Course_model> courses=courseRepository.courseAll();
		
		model.addAttribute("courses", courses);
		model.addAttribute("students", students);
		model.addAttribute("insertDto", new Student_insertDto());
		return "StuSignup";
	}
	
	@PostMapping("/studentInsert")
	public String studentInsert(Model model,
			@Valid @ModelAttribute("insertDto") Student_insertDto insertDto,
			BindingResult result) {
		
		if(result.hasErrors()) {
			model.addAttribute("students", studentRepository.studentAll());
			model.addAttribute("courses", courseRepository.courseAll());
			return "StuSignup";
		}
		
		String sPwd= AES.encrypt(insertDto.getS_password());
		
		String result1= studentRepository.studentInsert(insertDto.getS_id(),
													insertDto.getCourse_id(),
													insertDto.getS_name(),
													insertDto.getS_phone(),
													insertDto.getS_email(),
													sPwd);
		
		model.addAttribute("students", studentRepository.studentAll());
		model.addAttribute("courses", courseRepository.courseAll());
		model.addAttribute("res", result1);		
		model.addAttribute("insertDto", new Student_insertDto());
		return "StuSignup";
	}

	@GetMapping("/StuLogin")
	public String Login(Model model) {
		model.addAttribute("loginDto", new Student_loginDto());
		
		return "StuLogin";
	}

	@PostMapping("/stuLogin")
	public String studentLogin(Model model,
			   @Valid @ModelAttribute("loginDto") Student_loginDto loginDto,
			   BindingResult result) {
		
		if(result.hasErrors()) {
			return "StuLogin";
		}
		
		String lpwd = AES.encrypt(loginDto.getS_password());
		
		Map<String, String> result1 = studentRepository.studentLogin(loginDto.getS_phone(), lpwd);
		 	 
		 String msg= result1.get("result");
		   
		 System.out.println("Login Result1= " + msg);
		 
		 if("LOGIN SUCCESSFULLY".equalsIgnoreCase(msg)) {
			 return "redirect:/StudentMenu";
		 }else {
				model.addAttribute("loginDto", new Student_loginDto());
				model.addAttribute("res", msg);
				return "StuLogin";
		 }		
	}
	
	@GetMapping("/StudentEdit")
	public String StudentEdit(Model model) {
		model.addAttribute("updateDto",new Student_insertDto());
		model.addAttribute("findByIdDto",new Student_findByIdDto());
		return "StudentEdit";
	}
	
	@PostMapping("/studentGetId")
	public String studentSearch(Model model,
			 @Valid @ModelAttribute("findByIdDto") Student_findByIdDto findByIdDto,
			 BindingResult result) {
		model.addAttribute("updateDto",new Student_insertDto());
		
		if(result.hasErrors()) {
			return "StudentEdit";
		}
		
       Student_model student= studentRepository.stuFindById(findByIdDto.getS_id());
       
       if(student==null) {
   		model.addAttribute("res", "This student id is not found");
   		model.addAttribute("insertDto",new Student_insertDto());
   		return "StudentEdit";
   	   }
       else {
    	   
    	   if(student.getS_password() !=null) {
    		   student.setS_password(AES.decrypt(student.getS_password()));
    	   }
		
       Student_insertDto updateDto = new Student_insertDto();
       updateDto.setS_id(student.getS_id());
       updateDto.setCourse_id(student.getCourse_id());
       updateDto.setS_name(student.getS_name());
       updateDto.setS_phone(student.getS_phone());
       updateDto.setS_email(student.getS_email());
       updateDto.setS_password(student.getS_password());
       
       model.addAttribute("updateDto", updateDto);
       model.addAttribute("res", "Fetch the data");
		return "StudentEdit";
		
       }           
	}
	
	@PostMapping("/studentUpdate")
	public String studentUpdate(Model model,
			@Valid @ModelAttribute("updateDto") Student_insertDto updateDto,
			BindingResult result) {
		model.addAttribute("findByIdDto",new Student_findByIdDto());
		
		if(result.hasErrors()) {
			return "StudentEdit";
		}
		
		try{
			String result1 =studentRepository.studentUpdate(updateDto);
			model.addAttribute("res", result1);
			model.addAttribute("updateDto", updateDto);
		}
		catch(Exception e) {
			model.addAttribute("res", e.getMessage());
		}	
		return "StudentEdit";
	}
	@PostMapping("/studentDelete")
	 public String studentDelete(Model model,
			@Valid @ModelAttribute("findByIdDto") Student_findByIdDto findByIdDto,
			BindingResult result ) {
		model.addAttribute("insertDto",new Student_insertDto());
		
		if(result.hasErrors()) {
			return "StudentEdit";
		}
		
		String result1= studentRepository.stuDelete(findByIdDto.getS_id());
		model.addAttribute("res", result1);
		model.addAttribute("findByIdDto", new Student_findByIdDto());
		 return "StudentEdit";
	 }
	
	@GetMapping("/StudentMenu")
	public String StudentMenu() {
		return "StudentMenu";
	}
	
	@GetMapping("/courseDetails")
	public String courseDetails() {
		return "courseDetails";
	}
	
	@GetMapping("/Subject_exam")
	public String Subject_exam() {
		return "Subject_exam";
	}
	
	@GetMapping("/tutorial")
	public String tutorial() {
		return "tutorial";
	}
}
