package com.example.demo.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Service;

import com.example.demo.entity.User;
import com.example.demo.repo.UserRepo;

@Service
public class UserService {
	
	@Autowired
	  UserRepo userRepo;
	
	@Autowired
	AuthenticationManager authManager;
	
	  public User register(User user)
	  {
		  userRepo.save(user) ;
		  return user;
	  }

	public String verify(User user) {
		
		Authentication authentication=authManager.
				authenticate(new UsernamePasswordAuthenticationToken(user.getUsername(),user.getPassword()));
		if(authentication.isAuthenticated()) {
			return "success";
		}
		else {
			return "fail";
		}
	}

}
