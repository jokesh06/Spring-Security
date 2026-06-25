package com.example.demo.controller;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import org.springframework.security.web.csrf.CsrfToken;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.entity.Student;

import jakarta.servlet.http.HttpServletRequest;

@RestController
public class StudentController {
	
	List<Student> students = new ArrayList<>(
		    List.of(
		        new Student(1, "Ram", "30"),
		        new Student(2, "Kel", "42")
		    )
		);
	@GetMapping("/getStudents")
	public List<Student> getStudents()
	{
		 

		    return students;
	}
	//checking csrf
	@GetMapping("/CSRF-Token")
	public CsrfToken getCsrfToken(HttpServletRequest request)
	{
		      
			return (CsrfToken) request.getAttribute("_csrf");
		
	}
	
	
	@PostMapping("/addStudent")
	public Student addStudent(@RequestBody Student student) {
		   
		students.add(student);
	    
		return student;
		
		
	}
	
	


}
