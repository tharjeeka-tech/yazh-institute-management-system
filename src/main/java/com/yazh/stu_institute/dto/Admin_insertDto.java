package com.yazh.stu_institute.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;

public class Admin_insertDto {


    @NotNull(message = "Enter the passcode ID.")
	@Min(value = 1000, message = "Passcode must be at least 4 digits.")
	private Integer a_passcode;
	
	@NotBlank(message = "Enter the phone number.")
	@Pattern(regexp = "^[6-9]\\d{9}$", message = "Number must be 10 digits, starts with 6-9.")
	private String a_phone;
	
	@NotBlank(message = "Enter the password.")
	public String a_password;
	


	public Integer getA_passcode() {
		return a_passcode;
	}

	public void setA_passcode(Integer a_passcode) {
		this.a_passcode = a_passcode;
	}

	public String getA_phone() {
		return a_phone;
	}

	public void setA_phone(String a_phone) {
		this.a_phone = a_phone;
	}

	public String getA_password() {
		return a_password;
	}

	public void setA_password(String a_password) {
		this.a_password = a_password;
	}

	
	
	
}
