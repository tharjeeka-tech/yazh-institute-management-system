package com.yazh.stu_institute.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class Home_controller {
	
	@GetMapping("/")
	public String WelcomeHome() {
		
		return "WelcomeHome";
	}
	
	@GetMapping("/Home")
	public String Home() {
		
		return "Home";
	}

}
