package com.lpu.demo.Controller;

import java.util.List;

import org.aspectj.lang.annotation.DeclareMixin;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.lpu.demo.entity.College;
import com.lpu.demo.service.CollegeService;

@RestController
public class CollegeController {
	
	@Autowired
	private CollegeService cllgservice;
	
	
	@PostMapping("/college")
	public College saveCollege(@RequestBody College college) {
		return cllgservice.saveCllg(college);
	}
	
	@PostMapping("/college/list")
	public List<College> saveAllCllg(@RequestBody List<College> collegelist){
		return cllgservice.saveAllCllg(collegelist);
	}
	
	@GetMapping("/college")
	public List<College> findByname(@RequestParam String name){
		return cllgservice.findByname(name);
	}
	
	@GetMapping("college/all")
	public List<College> findAll() {
		return cllgservice.findAllCllg();
	}
	
	
	

}
