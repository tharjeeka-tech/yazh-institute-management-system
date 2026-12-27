package com.yazh.stu_institute.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "admin_tbl")
public class Admin_model {
	
	@Id
	private Integer a_passcode;
	private String a_phone;
	public String a_password;
	public Admin_model() {
		super();
		// TODO Auto-generated constructor stub
	}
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
