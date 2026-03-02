package com.lpu.demo.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.lpu.demo.entity.Student;

@Repository
public interface StudentRepo extends JpaRepository<Student, Integer> {

}
