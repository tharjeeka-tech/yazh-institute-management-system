package com.yazh.stu_institute.repository;



import java.util.List;

import org.springframework.stereotype.Repository;


import com.yazh.stu_institute.dto.Course_updateDto;
import com.yazh.stu_institute.model.Course_model;

import jakarta.persistence.EntityManager;
import jakarta.persistence.ParameterMode;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.StoredProcedureQuery;

@Repository
public class CourseRepository {

 @PersistenceContext	
 private EntityManager entityManager;
 
 //insert
 public String CourseInsert(Long course_id,String course_name,Integer course_duration,
		 Long course_fee) {
	 
	 StoredProcedureQuery query=entityManager
			 .createStoredProcedureQuery("sp_course_insert")
			 .registerStoredProcedureParameter("course_id", Long.class, ParameterMode.IN)
			 .registerStoredProcedureParameter("course_name", String.class, ParameterMode.IN)
			 .registerStoredProcedureParameter("course_duration", Integer.class, ParameterMode.IN)
			 .registerStoredProcedureParameter("course_fee", Long.class, ParameterMode.IN)
			 .registerStoredProcedureParameter("result", String.class, ParameterMode.OUT);
	 
	 query.setParameter("course_id", course_id);
	 query.setParameter("course_name", course_name);
	 query.setParameter("course_duration", course_duration);
	 query.setParameter("course_fee", course_fee);
	 
	 try {
		    query.execute();
		    return (String) query.getOutputParameterValue("result");
		} catch (Exception e) {
		    return "Course insertion failed: " + e.getMessage();
		}

 }
 //update
 public String CourseUpdate(Course_updateDto  updateDto ) {
	 StoredProcedureQuery query = entityManager.createStoredProcedureQuery("sp_course_update");
	 
	 query.registerStoredProcedureParameter("course_id", Long.class, ParameterMode.IN);
	 query.registerStoredProcedureParameter("course_name", String.class, ParameterMode.IN);
	 query.registerStoredProcedureParameter("course_duration", Integer.class, ParameterMode.IN);
	 query.registerStoredProcedureParameter("course_fee", Long.class, ParameterMode.IN);
	 query.registerStoredProcedureParameter("result", String.class, ParameterMode.OUT);
	 
	 query.setParameter("course_id", updateDto.getCourse_id() );
	 query.setParameter("course_name", updateDto.getCourse_name());
	 query.setParameter("course_duration", updateDto.getCourse_duration());
	 query.setParameter("course_fee", updateDto.getCourse_fee());
	 query.execute();
	 
	 return (String) query.getOutputParameterValue("result");
 }
 //delete
 public String CourseDelete(Long course_id) {
	 StoredProcedureQuery query = entityManager.createStoredProcedureQuery("sp_course_delete");
	 
	 query.registerStoredProcedureParameter("course_id", Long.class, ParameterMode.IN);
	 query.registerStoredProcedureParameter("result", String.class, ParameterMode.OUT);
	 
     query.setParameter("course_id", course_id); 
	 query.execute();
			  
	 return (String) query.getOutputParameterValue("result");	 
 }

 @SuppressWarnings("unchecked")  
 public Course_model courseFindById(Long course_id) {

	    StoredProcedureQuery query = entityManager
	            .createStoredProcedureQuery("sp_getCourse_byId", Course_model.class)
	            .registerStoredProcedureParameter("course_id", Long.class, ParameterMode.IN)
	            .registerStoredProcedureParameter("result", String.class, ParameterMode.OUT);
	       	 

	    query.setParameter("course_id", course_id);
	    query.execute();

	    List<Course_model> list = query.getResultList();
	    return (list == null || list.isEmpty()) ? null : list.get(0);
	    
//	    if (list == null || list.isEmpty()) {
//	        return null;
//	    } else {
//	        return list.get(0);
//	    }
	    
	    
		/*
		 * “When querying by a primary key, the database guarantees uniqueness, so the
		 * repository should return a single entity or null. Returning a list adds
		 * unnecessary complexity and violates clean repository design.”
		 */
	}

 @SuppressWarnings("unchecked")
	public List<Course_model> courseAll(){	
		StoredProcedureQuery query= entityManager.createStoredProcedureQuery("sp_course_getAll", Course_model.class);
		
		return query.getResultList();
				
	}
	
	
}
