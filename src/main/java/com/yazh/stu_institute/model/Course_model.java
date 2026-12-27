package com.yazh.stu_institute.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "course_tbl")
public class Course_model {
	@Id
	private Long course_id;
	private String course_name;
	private Integer course_duration;
	private Long course_fee;
	public Course_model() {
		super();
		// TODO Auto-generated constructor stub
	}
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
