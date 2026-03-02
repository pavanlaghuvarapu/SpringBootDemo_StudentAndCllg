package com.lpu.demo.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.lpu.demo.entity.Student;
import com.lpu.demo.repository.StudentRepo;

@Service
public class StudentService {
	
	@Autowired
	private StudentRepo repo;
	
	public Student saveStu(Student student) {
		return repo.save(student);
	}
	
	
	
	public Student findStu(int id) {
		return repo.findById(id).orElse(null);
	}
	
	public void deleteStu(int id) {
		repo.deleteById(id);
	}
	
	public void delete(Student student) {
		repo.delete(student);
	}
	
	
	public List<Student> findAllStu(){
		return repo.findAll();
	}
	
	
	 
	 public List<Student> saveAllStudents(List<Student> students) {
		    return repo.saveAll(students);
		}

}
