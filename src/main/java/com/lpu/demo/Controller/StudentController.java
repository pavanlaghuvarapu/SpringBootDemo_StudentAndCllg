package com.lpu.demo.Controller;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/lpu")  //used to give common starting url
public class StudentController {
	
	@RequestMapping("/m1")  //no need of specific method 
	public String m1() {
		return "saved m1";
	}
	
	@PostMapping("/student")  //matches the method that it should be post only 
	public String saveStudent() {
		return "student saved";
	}
	
	

}


