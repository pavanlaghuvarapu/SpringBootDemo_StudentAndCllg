package com.lpu.demo.Controller;

import java.util.List;

import org.aspectj.lang.annotation.DeclareMixin;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.lpu.demo.entity.Student;
import com.lpu.demo.service.StudentService;

@RestController
public class StuController {

	@Autowired
	private StudentService service;

	
	//save student 
	@PostMapping("/stu")
	public Student saveStudent(@RequestBody Student student) {
		return service.saveStu(student);

	}

	//find student by id
	@GetMapping("/stu/{id}")
	public Student findStudentbyid(@PathVariable int id) {
		return service.findStu(id);
	}

	// delete By id
	@DeleteMapping("/stu")
	public void deleteStudentbyid(@RequestParam int id) {
		service.deleteStu(id);

	}
	//delete whole student
	@DeleteMapping("/stu/d")
	public void deleteStudent(@RequestBody Student student) {
		service.delete(student);
	}

	// finAll students
	@GetMapping("/stu")
	public List<Student> findStudent() {
		return service.findAllStu();
	}

	// saveAll students
	@PostMapping("/stu/all")
	public List<Student> saveAllStudents(@RequestBody List<Student> students) {
		return service.saveAllStudents(students);
	}

}
