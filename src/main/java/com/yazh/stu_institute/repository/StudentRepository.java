package com.yazh.stu_institute.repository;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.stereotype.Repository;

import com.yazh.stu_institute.dto.Student_insertDto;

import com.yazh.stu_institute.model.Student_model;

import jakarta.persistence.EntityManager;
import jakarta.persistence.ParameterMode;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.StoredProcedureQuery;

@Repository
public class StudentRepository {
	
	@PersistenceContext
	private  EntityManager entityManager;
	
	
	//insert
	public String studentInsert(Long s_id,Long course_id,String s_name,String s_phone,
			String s_email,String s_password) {
		
		StoredProcedureQuery query = entityManager.createStoredProcedureQuery("sp_stu_insert")
				.registerStoredProcedureParameter("s_id", Long.class, ParameterMode.IN)
				.registerStoredProcedureParameter("course_id", Long.class, ParameterMode.IN)
				.registerStoredProcedureParameter("s_name", String.class, ParameterMode.IN)
				.registerStoredProcedureParameter("s_phone", String.class, ParameterMode.IN)
				.registerStoredProcedureParameter("s_email", String.class, ParameterMode.IN)
				.registerStoredProcedureParameter("s_password", String.class, ParameterMode.IN)
				.registerStoredProcedureParameter("result", String.class, ParameterMode.OUT);
		
		query.setParameter("s_id", s_id);
		query.setParameter("course_id", course_id);
		query.setParameter("s_name", s_name);
		query.setParameter("s_phone", s_phone);
		query.setParameter("s_email", s_email);
		query.setParameter("s_password", s_password);
		
		query.execute();
		
		return (String) query.getOutputParameterValue("result"); 
	}
	
	//login
	public Map<String, String> studentLogin(String s_phone, String s_password){
		
		StoredProcedureQuery query =entityManager.createStoredProcedureQuery("sp_stu_login")
				.registerStoredProcedureParameter("s_phone", String.class, ParameterMode.IN)
				.registerStoredProcedureParameter("s_password", String.class, ParameterMode.IN)
				.registerStoredProcedureParameter("result", String.class, ParameterMode.OUT);
		
		query.setParameter("s_phone", s_phone);
		query.setParameter("s_password", s_password);
		query.execute();
		
		Map<String, String> result =new HashMap<String, String>();
		
		result.put("result", (String) query.getOutputParameterValue("result"));
						
		return result;
	}
	
	//update
	public String studentUpdate(Student_insertDto insertDto) {
		
		StoredProcedureQuery query= entityManager.createStoredProcedureQuery("sp_stu_update")
				.registerStoredProcedureParameter("s_id", Long.class, ParameterMode.IN)
				.registerStoredProcedureParameter("course_id", Long.class, ParameterMode.IN)
				.registerStoredProcedureParameter("s_name", String.class, ParameterMode.IN)
				.registerStoredProcedureParameter("s_phone", String.class, ParameterMode.IN)
				.registerStoredProcedureParameter("s_email", String.class, ParameterMode.IN)
				.registerStoredProcedureParameter("s_password", String.class, ParameterMode.IN)
				.registerStoredProcedureParameter("result", String.class, ParameterMode.OUT);		
		
		query.setParameter("s_id", insertDto.getS_id() );
		query.setParameter("course_id", insertDto.getCourse_id());
		query.setParameter("s_name", insertDto.getS_name());
		query.setParameter("s_phone", insertDto.getS_phone());
		query.setParameter("s_email", insertDto.getS_email());
		query.setParameter("s_password", insertDto.getS_password());		
		
		return (String) query.getOutputParameterValue("result"); 		
	}

//find by id, output is one , so using List 
	
	@SuppressWarnings("unchecked") // this annotation is helps to avoid unwanted warning
	public Student_model stuFindById(Long s_id){
		StoredProcedureQuery query = entityManager.createStoredProcedureQuery("sp_stu_getById", Student_model.class)
				.registerStoredProcedureParameter("s_id", Long.class, ParameterMode.IN)
				.registerStoredProcedureParameter("result", String.class, ParameterMode.OUT);
		
		
				query.setParameter("s_id", s_id);
				query.execute();
	

			    List<Student_model> list = query.getResultList();
			    if (list == null || list.isEmpty()) {
		        return null;
		         } else {
		        return list.get(0);
			    }
	}
	
	//delete
	public String stuDelete(Long s_id) {
		
		StoredProcedureQuery query= entityManager.createStoredProcedureQuery("sp_stu_delete")
				.registerStoredProcedureParameter("s_id", Long.class, ParameterMode.IN)
				.registerStoredProcedureParameter("result", String.class, ParameterMode.OUT);
		
		query.setParameter("s_id", s_id);
		query.execute();
				
		return (String) query.getOutputParameterValue("result");
	}
	
	//get all
	
	@SuppressWarnings("unchecked")
	public List<Student_model> studentAll(){	
		StoredProcedureQuery query= entityManager.createStoredProcedureQuery("sp_stu_getAll", Student_model.class)
				.registerStoredProcedureParameter("result", String.class, ParameterMode.OUT);
		
		return query.getResultList();
				
	}
} 
