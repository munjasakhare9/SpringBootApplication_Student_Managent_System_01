package com.demo.service;

import java.util.List;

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
	public Student save(Student s) {
		return sd.save(s);
	}

	@Override
	public Student findByName(String id) {
		// TODO Auto-generated method stub
		return null;
	}

}
