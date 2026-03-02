package com.lpu.demo.Controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.lpu.demo.entity.Student;

@RestController
public class MyController {
	
	
	//URL -> https://localhost:8080/hi
	@GetMapping("/hi")
	public String requestHi() {
		return "byeeeeeeeeeee";
	}
	
	
	//Method ->GET
	//URL -> http://localhost:8080/takedata?id=108&name=pavan
	@GetMapping("/takedata")
	public String requestData(@RequestParam int id,@RequestParam String name) {
		return "ID="+id+" Name = "+name;
	}
	
	//Method->get
	//URL -> http://localhost:8080/location?id=108&name=pavan&location=piduguralla
	@GetMapping("/location")
	public String requestd(@RequestParam int id,@RequestParam String name,@RequestParam String location) {
		return "ID : "+id+" Name: "+name+" Location: "+location;
		
	}
	
	//URL -> http://localhost:8080/takeData/108/pavankumar
	@GetMapping("/takeData/{id}/{name}")
	public String takedata(@PathVariable int id,@PathVariable String name) {
		return "ID: "+id+"Name: "+name;
	}
	
	
	//URL ->http://localhost:8080/student/11/college/12
	@GetMapping("/student/{sid}/college/{cid}")
	public String studentdata(@PathVariable int sid,@PathVariable int cid) {
		return "SID: "+sid+" CID: "+cid;
		
	}
	
	
	//here request header is used for the data which we wnat to be store private or should not be sent the dta in the url
	@GetMapping("/takeData5")
	public String takeData5(@RequestHeader int id,@RequestHeader String name) {
		return "ID: "+id+"Name :"+name;
	}
	
	
	
	//Request Body means the hide the data and send the data in the headers
	@GetMapping("/student")
	public Student jsonObject(@RequestBody Student s) {
		return s;
	}
	
	
	
	
	
	
	
	
	
	
	
	

}
