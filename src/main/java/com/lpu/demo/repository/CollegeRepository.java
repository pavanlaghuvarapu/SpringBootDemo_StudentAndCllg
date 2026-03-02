package com.lpu.demo.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.lpu.demo.entity.College;

@Repository
public interface CollegeRepository  extends JpaRepository<College, Integer>{

	
	
	
//custom method
	List<College> findByName(String name);
	College findByNameAndLocation(String name,String loc);
	
	
	//custom query
	@Query(nativeQuery = true,value = "select * from College")
	List<College> getCollegeByName(String name);
}
