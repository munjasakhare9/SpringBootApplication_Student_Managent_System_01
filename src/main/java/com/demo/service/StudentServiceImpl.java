package com.demo.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.demo.model.Student;
import com.demo.repository.StudentDAO;

@Service
@Transactional
public class StudentServiceImpl implements StudentService {

	@Autowired
	private StudentDAO sd;

	public List<Student> findAll() {
		return sd.findAll();
	}

	@Override
	public Optional<Student> findById(Integer id) {
		return sd.findById(id);
	}
	
	@Override
	public Student save(Student s) {
		return sd.save(s);
	}
	
	public Student update(Student s) {
		return sd.save(s);
	}

	@Override
	public void deleteById(Integer id) {
		sd.deleteById(id);
	}

}
