package com.example.demo.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.entity.User;
import com.example.demo.service.JWTservice;
import com.example.demo.service.UserService;

@RestController
public class UserController {
	
	@Autowired
	UserService userService;
	@Autowired
	JWTservice jwtService;
	
	BCryptPasswordEncoder bycryptPasswordEncoder=new BCryptPasswordEncoder(12);
	
      @PostMapping("/register")
	   public User register(@RequestBody User user)
	   {
    	  user.setPassword(bycryptPasswordEncoder.encode(user.getPassword())) ;
    	  
		   return userService.register(user); 
	   }
      @PostMapping("/login")
      public String login (@RequestBody User user)
      {
    	  userService.verify(user);  
    	 return  jwtService.generateToken(user);
      }
}
