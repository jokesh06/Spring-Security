package com.example.demo.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import jakarta.servlet.http.HttpServletRequest;

@RestController
public class HomeController {
	@GetMapping("/")
	public String display(HttpServletRequest session) {
		
		
		return "Welcome to spring security session" +session.getSession().getId();
       
    }

}
