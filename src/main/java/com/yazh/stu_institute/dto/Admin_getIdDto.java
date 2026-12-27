package com.yazh.stu_institute.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;

public class Admin_getIdDto {
	
	 @NotNull(message = "Enter the passcode ID.")
		@Min(value = 1000, message = "Passcode must be at least 4 digits")
		private Integer a_passcode;

	public Integer getA_passcode() {
		return a_passcode;
	}

	public void setA_passcode(Integer a_passcode) {
		this.a_passcode = a_passcode;
	}
	 
	 

}
