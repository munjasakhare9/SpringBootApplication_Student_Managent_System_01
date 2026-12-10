package com.demo.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.demo.model.Student;

@Repository
public interface StudentDAO extends JpaRepository<Student, Integer> {

	public List<Student> findAll();

	public Student save(Student s);

	public Student findByName(String id);

}
