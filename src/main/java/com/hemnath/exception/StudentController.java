package com.hemnath.exception;

import java.util.ArrayList;
import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping(path = "/api/student")
public class StudentController {
		
	private List<Student> students = new ArrayList<>();
	
	public StudentController() {
		students.add(new Student(1,"Hemnath","hemnath@gmail.com","10"));
		students.add(new Student(2,"John","john@gmail.com","9"));
		students.add(new Student(3,"Sam","sam@gmail.com","11"));
	}
	
	@GetMapping("v1/{studentId}")
	public ResponseEntity<Student> getStudentByID(@PathVariable int studentId){		
		Student result = students.stream()
									.filter(student -> student.getId() == studentId)
									.findFirst()
									.orElse(null);
		
		if(result == null) {
			throw new StudentNotFoundException("Student Id is not found: " + studentId);
		}
		
		return ResponseEntity.ok(result);
	}
	
	@PostMapping
	public ResponseEntity<Student> createStudent(@RequestBody Student student){
		Student result = students.stream()
									.filter(val -> val.getId() == student.getId())
									.findFirst()
									.orElse(null);
		
		if(result != null) {
			throw new StudentAlreadyExistException("Student already exists: ",student);
		}
		
		students.add(student);
		return ResponseEntity.status(HttpStatus.CREATED).body(student);
	}
}
