package com.yazh.stu_institute.repository;


import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.stereotype.Repository;

import com.yazh.stu_institute.dto.Admin_updateDto;
import com.yazh.stu_institute.model.Admin_model;

import jakarta.persistence.EntityManager;
import jakarta.persistence.ParameterMode;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.StoredProcedureQuery;

@Repository
public class AdminRepository {
	
	@PersistenceContext
	private EntityManager entityManager;
	
	public String adminInsert(Integer a_passcode,String a_phone,String a_password) {
		
		StoredProcedureQuery query= entityManager.createStoredProcedureQuery("sp_admin_insert")
				.registerStoredProcedureParameter("a_passcode", Integer.class, ParameterMode.IN)
				.registerStoredProcedureParameter("a_phone", String.class, ParameterMode.IN)
				.registerStoredProcedureParameter("a_password", String.class, ParameterMode.IN)
				.registerStoredProcedureParameter("result", String.class, ParameterMode.OUT);
		
		query.setParameter("a_passcode", a_passcode);
		query.setParameter("a_phone", a_phone);
		query.setParameter("a_password", a_password);
		query.execute();
		
		return (String) query.getOutputParameterValue("result");
	}

		public String adminUpdate(Admin_updateDto updateDto) {
			
			StoredProcedureQuery query = entityManager.createStoredProcedureQuery("sp_admin_update")
					.registerStoredProcedureParameter("a_passcode", Integer.class, ParameterMode.IN)
					.registerStoredProcedureParameter("a_phone", String.class, ParameterMode.IN)
					.registerStoredProcedureParameter("a_password", String.class, ParameterMode.IN)
					.registerStoredProcedureParameter("result", String.class, ParameterMode.OUT);
			
			query.setParameter("a_passcode", updateDto.getA_passcode());
			query.setParameter("a_phone", updateDto.getA_phone());
			query.setParameter("a_password", updateDto.getA_password());		
			query.execute();
			
			return (String) query.getOutputParameterValue("result");
		}
	


		public Map<String, String>  adminLogin(String a_phone, String a_password){
			
			StoredProcedureQuery query= entityManager
					.createStoredProcedureQuery("sp_admin_login")				
					.registerStoredProcedureParameter("a_phone", String.class, ParameterMode.IN)
					.registerStoredProcedureParameter("a_password", String.class, ParameterMode.IN)
					.registerStoredProcedureParameter("result", String.class, ParameterMode.OUT)
					.registerStoredProcedureParameter("a_passcode", Integer.class, ParameterMode.OUT);
			
			query.setParameter("a_phone", a_phone);
			query.setParameter("a_password", a_password);
			query.execute();
			
			Map<String, String> result =new HashMap<String, String>();
			
			result.put("result", (String) query.getOutputParameterValue("result"));
			
			 Integer passcode = (Integer) query.getOutputParameterValue("a_passcode");
			 result.put("a_passcode", passcode != null ? passcode.toString() : null);
			    
			return result;
			
		}
		 //delete
		 public String adminDelete( Integer a_passcode) {
			 StoredProcedureQuery query = entityManager.createStoredProcedureQuery("sp_admin_delete");
			 
			 query.registerStoredProcedureParameter("a_passcode", Integer.class, ParameterMode.IN);
			 query.registerStoredProcedureParameter("result", String.class, ParameterMode.OUT);
			 
		     query.setParameter("a_passcode", a_passcode); 
			 query.execute();
					  
			 return (String) query.getOutputParameterValue("result");	 
		 }
		
		
		@SuppressWarnings("unchecked")  
		public List<Admin_model> adminGetById(Integer a_passcode){
			StoredProcedureQuery query= entityManager.createStoredProcedureQuery("sp_admin_get_id", Admin_model.class)
					.registerStoredProcedureParameter("a_passcode", Integer.class, ParameterMode.IN);
				query.setParameter("a_passcode", a_passcode);
			
			return query.getResultList();
		}
		 
		
		@SuppressWarnings("unchecked")  
		public List<Admin_model> adminGetAll(){
			
			StoredProcedureQuery query= entityManager.createStoredProcedureQuery("sp_admin_getAll", Admin_model.class);
			return query.getResultList();
		}
}
