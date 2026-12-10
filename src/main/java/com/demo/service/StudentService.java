package com.demo.service;

import java.util.List;

import com.demo.model.Student;

public interface StudentService {
	public List<Student> findAll();

	public Student save(Student s);

	public Student findByName(String id);
}
