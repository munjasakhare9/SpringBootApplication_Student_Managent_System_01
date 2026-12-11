package com.demo.service;

import java.util.List;
import java.util.Optional;

import com.demo.model.Student;

public interface StudentService {

	public List<Student> findAll();

	public Optional<Student> findById(Integer id);

	public Student save(Student s);

	public Student update(Student s);

	public void deleteById(Integer id);

}
