package com.yazh.stu_institute.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;

public class Student_loginDto {
	
	@NotBlank(message = "Please Enter the phone number.")
	@Pattern(regexp = "^[6-9]\\d{9}$", message = "Number must be 10 digits, starts with 6-9")
	private String s_phone;
	
	@NotBlank(message = "Enter the Password.")
	private String s_password;

	public String getS_phone() {
		return s_phone;
	}

	public void setS_phone(String s_phone) {
		this.s_phone = s_phone;
	}

	public String getS_password() {
		return s_password;
	}

	public void setS_password(String s_password) {
		this.s_password = s_password;
	}
	
	

}
