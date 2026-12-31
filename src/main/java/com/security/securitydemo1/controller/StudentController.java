package com.security.securitydemo1.controller;

import com.security.securitydemo1.model.Student;
import org.springframework.security.web.csrf.CsrfToken;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

@RestController
public class StudentController {

	private List<Student> students = new ArrayList<>(Arrays.asList(
			new Student("Suseendar",101,"Java"),
			new Student("Jeeva",102,"Python"),
			new Student("Siva",103,"Cyber Security")
	));

	@GetMapping("/students")
	public List<Student> getStudents(){
		return students;
	}

	@PostMapping("/addStudent")
	public Boolean addStudent(@RequestBody Student student){
		return students.add(student);
	}

	@GetMapping("/csrf")
	public CsrfToken getCsrfToken(CsrfToken csrfToken){
		return csrfToken;
	}


}
