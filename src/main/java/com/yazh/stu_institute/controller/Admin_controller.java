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

import com.yazh.stu_institute.dto.Admin_getIdDto;
import com.yazh.stu_institute.dto.Admin_insertDto;
import com.yazh.stu_institute.dto.Admin_loginDto;
import com.yazh.stu_institute.dto.Admin_updateDto;
import com.yazh.stu_institute.model.Admin_model;
import com.yazh.stu_institute.repository.AdminRepository;

import PS.AES;
import jakarta.validation.Valid;

@Controller
public class Admin_controller {
	
	@Autowired
	private AdminRepository adminRepository;
	
	
	@GetMapping("/AdminSignup")
	public String AdminSingup(Model model) {
				
		model.addAttribute("insertDto", new Admin_insertDto());		
		return "AdminSignup";
	}
	
	@PostMapping("/AdminSignup")
	public String AdminInsert(Model model,
			@Valid @ModelAttribute("insertDto") Admin_insertDto insertDto,
			BindingResult result) {
		
		if(result.hasErrors()) {
			return "AdminSignup";
		} 
		
		String insertPassword= AES.encrypt(insertDto.getA_password());
		
		String res=  adminRepository.adminInsert(insertDto.getA_passcode(), 
				                                 insertDto.getA_phone(),
				                                 insertPassword);
		
		model.addAttribute("res", res);
		model.addAttribute("insertDto", new Admin_insertDto());		
		return "AdminSignup";
	}

	

	@GetMapping("/Admin")
	public String Login(Model model) {
		
		model.addAttribute("loginDto", new Admin_loginDto());
		return "Admin";
	}
	

	@PostMapping("/Admin")
	public String AdminLogin(Model model,
			   @Valid @ModelAttribute("loginDto")  Admin_loginDto loginDto,
			   BindingResult result) {
		
		if(result.hasErrors()) {
			return "Admin";
		}
		
		String logPassword= AES.encrypt(loginDto.getA_password());
		
     Map<String, String> res =adminRepository.adminLogin(loginDto.getA_phone(),
    		                                                logPassword);
     System.out.println(res);

     if (res.get("result") != null &&
    	        res.get("result").contains("LOGIN SUCCESSFULLY")) {

    	        return "redirect:/Course";
     }else {
    	 model.addAttribute("loginDto", new Admin_loginDto());
         model.addAttribute("res", res);
        
         return "Admin"; 
     }   
	}
	
	@GetMapping("/Ad_resetUpdate")
	public String Ad_resetUpdate(Model model) {		
		model.addAttribute("getIdDto", new Admin_getIdDto()); //search 
		model.addAttribute("updateDto", new Admin_updateDto());  //update
		return "Ad_resetUpdate";
	}
	
	@PostMapping("/AdminSearch")
	public String AdminSearch(Model model,
			   @Valid @ModelAttribute("getIdDto") Admin_getIdDto getIdDto,
			   BindingResult result) {

		model.addAttribute("updateDto", new Admin_updateDto());
		
		      if(result.hasErrors()) {
		    	  return "Ad_resetUpdate";
		      }	      
		      List<Admin_model> admins =
		    	        adminRepository.adminGetById(getIdDto.getA_passcode());

		    	if (admins == null || admins.isEmpty()) {
		    	    model.addAttribute("res", "No Passcode found.");
		    	    return "Ad_resetUpdate";
		    	}
		    	Admin_model admin = admins.get(0);
		    	
		    	if(admin!=null) {
		    		admin.setA_password(AES.decrypt(admin.getA_password()));
		    	}
	
		Admin_updateDto updateDto= new Admin_updateDto();
		updateDto.setA_passcode(admin.getA_passcode());
		updateDto.setA_phone(admin.getA_phone());
		updateDto.setA_password(admin.getA_password());
		
		model.addAttribute("res", "Data fetched successfully");
	    model.addAttribute("updateDto", updateDto);
		return "Ad_resetUpdate";
	}
	
	@PostMapping("/adminUpdate")
	public String adminUpdate(Model model,
			  @Valid @ModelAttribute("updateDto") Admin_updateDto updateDto,
			  BindingResult result) {
		model.addAttribute("getIdDto", new Admin_getIdDto());
		
		if(result.hasErrors()) {
			model.addAttribute("res", "Validation failed. fix the errors below");
			return "Ad_resetUpdate";
		}
		 try{
			 String encryptedPwd = AES.encrypt(updateDto.getA_password());
		        updateDto.setA_password(encryptedPwd);
			 
			 String result1= adminRepository.adminUpdate(updateDto);
			 model.addAttribute("res", result1);
			 model.addAttribute("updateDto",updateDto);
		 }
		 catch (IllegalArgumentException ex) { // customize exception
				model.addAttribute("res", ex.getMessage());
			}
		
		return "Ad_resetUpdate";
	}
	
	@PostMapping("/adminDelete")
	public String adminDelete(Model model,
			 @ModelAttribute("getIdDto") Admin_getIdDto getIdDto) {
		model.addAttribute("updateDto", new Admin_updateDto()); 		
		String deleteResult= adminRepository.adminDelete(getIdDto.getA_passcode());
		
		model.addAttribute("res", deleteResult);
		model.addAttribute("deleteDto", new Admin_getIdDto());
		return "Ad_resetUpdate";
	}
}
