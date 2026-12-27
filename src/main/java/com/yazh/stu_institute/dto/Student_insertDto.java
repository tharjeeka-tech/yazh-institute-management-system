package com.yazh.stu_institute.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;

public class Student_insertDto {
	
	@NotNull(message = "Enter the Student ID.")
	private Long s_id;
	
	@NotNull(message = "Enter the Course ID.")
	private Long course_id;
	
	@NotBlank(message = "Please Enter the name.")
	@Pattern(regexp = "^[A-Za-z]{1,50}$", message = "Name must be 1-50 Alphabetic Characters")
	private String s_name;
	
	@NotBlank(message = "Please Enter the phone number.")
	@Pattern(regexp = "^[6-9]\\d{9}$", message = "Number must be 10 digits, starts with 6-9")
	private String s_phone;
	
	@NotBlank(message = "Enter the EMAIL.")
	@Pattern(regexp = "^[a-zA-Z0-9_+&*-]+(?:\\.[a-zA-Z0-9_+&*-]+)*@"
			+ "(?:[a-zA-Z0-9-]+\\.)+[a-zA-Z]{2,7}$", message = "Invalid email format")
	private String s_email;
	
	@NotBlank(message = "Enter the Password.")
	private String s_password;

	public Long getS_id() {
		return s_id;
	}

	public void setS_id(Long s_id) {
		this.s_id = s_id;
	}

	public Long getCourse_id() {
		return course_id;
	}

	public void setCourse_id(Long course_id) {
		this.course_id = course_id;
	}

	public String getS_name() {
		return s_name;
	}

	public void setS_name(String s_name) {
		this.s_name = s_name;
	}

	public String getS_phone() {
		return s_phone;
	}

	public void setS_phone(String s_phone) {
		this.s_phone = s_phone;
	}

	public String getS_email() {
		return s_email;
	}

	public void setS_email(String s_email) {
		this.s_email = s_email;
	}

	public String getS_password() {
		return s_password;
	}

	public void setS_password(String s_password) {
		this.s_password = s_password;
	}
	
	

}
