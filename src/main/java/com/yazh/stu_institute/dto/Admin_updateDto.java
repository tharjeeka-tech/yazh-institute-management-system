package com.yazh.stu_institute.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;


public class Admin_updateDto {

	  @NotNull
		@Min(1)
		private Integer a_passcode;
		
		@NotBlank
		private String a_phone;
		
		@NotBlank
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
