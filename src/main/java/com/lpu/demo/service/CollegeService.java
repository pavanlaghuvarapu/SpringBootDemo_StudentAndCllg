package com.lpu.demo.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.lpu.demo.entity.College;
import com.lpu.demo.repository.CollegeRepository;

@Service
public class CollegeService {
	
	@Autowired
	private CollegeRepository cllgrepo;
	
	//save
	public College saveCllg(College college) {
		return cllgrepo.save(college);
	}
	
	//save all 
	public List<College> saveAllCllg(List<College> collegelist){
		return cllgrepo.saveAll(collegelist);
	}
	
	//delete by clg id
	public void deleteCllg(int id) {
		 cllgrepo.deleteById(id);
	}
	
	//delete whole cllg
	public void deleteallCllg(College college) {
		cllgrepo.delete(college);
	}
	
	//findby id
	public College findCllgbyid(int id) {
		return cllgrepo.findById(id).orElse(null);
	}
	
	//findAll
	public List<College> findallCollege() {
		return cllgrepo.findAll();
	}
	
	//findbyname
	public List<College> findByname(String name){
		return cllgrepo.findByName(name);
	}
	//finAll
	public List<College> findAllCllg(){
		return cllgrepo.findAll();
	}
	
	
	
	

}
