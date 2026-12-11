package com.demo.contoller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.demo.model.Student;
import com.demo.service.StudentService;

@RestController
public class StudentController {

	@Autowired
	private StudentService ss;

	@GetMapping("/getAll")
	@CrossOrigin(origins = "http://127.0.0.1:5500")
	public List<Student> findAll() {
		return ss.findAll();
	}

	@GetMapping("/student/{id}")
	public Student findById(@PathVariable Integer id) {
		return ss.findById(id).orElse(null);
	}

	// localhost:9500/addStudent
	@PostMapping("/addStudent")
	public Student save(@RequestBody Student s) {
		return ss.save(s);
	}

	@PutMapping("/updateStudent")
	public Student update(@RequestBody Student s) {
		return ss.update(s);
	}

	@DeleteMapping("/deleteStudent/{id}")
	public String deleteById(@PathVariable Integer id) {
		ss.deleteById(id);
		return "Student deleted successfully...";
	}

}
