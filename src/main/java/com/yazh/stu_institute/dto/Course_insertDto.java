package com.yazh.stu_institute.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;


public class Course_insertDto {
	
	@NotNull(message = "Enter the ID.")
    private Long course_id;

    @NotBlank(message = "Enter the Course Name.")
    private String course_name;

    @NotNull(message = "Enter the Course Duration.")
    @Min(value = 1, message = "Duration must be at least 1")
    private Integer course_duration;

    @NotNull(message = "Enter the Course Fee.")
    @Min(value = 0, message = "Fee must be positive")
    private Long course_fee;
	public Long getCourse_id() {
		return course_id;
	}

	public void setCourse_id(Long course_id) {
		this.course_id = course_id;
	}

	public String getCourse_name() {
		return course_name;
	}

	public void setCourse_name(String course_name) {
		this.course_name = course_name;
	}

	public Integer getCourse_duration() {
		return course_duration;
	}

	public void setCourse_duration(Integer course_duration) {
		this.course_duration = course_duration;
	}

	public Long getCourse_fee() {
		return course_fee;
	}

	public void setCourse_fee(Long course_fee) {
		this.course_fee = course_fee;
	}

	
}
