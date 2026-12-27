package com.yazh.stu_institute.dto;


import jakarta.validation.constraints.NotNull;

public class Course_findByIdDto {

	@NotNull(message = "Enter the ID.")
	private Long course_id;

	public Long getCourse_id() {
		return course_id;
	}

	public void setCourse_id(Long course_id) {
		this.course_id = course_id;
	}
	
	
}
