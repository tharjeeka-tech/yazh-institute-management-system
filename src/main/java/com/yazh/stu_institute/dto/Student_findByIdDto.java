package com.yazh.stu_institute.dto;


import jakarta.validation.constraints.NotNull;

public class Student_findByIdDto {

	@NotNull(message = "Enter the ID.")
	private Long s_id;

	public Long getS_id() {
		return s_id;
	}

	public void setS_id(Long s_id) {
		this.s_id = s_id;
	}
	
	
}
