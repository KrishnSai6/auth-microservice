package com.example.auth_service.service;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.auth_service.entity.User;
import com.example.auth_service.reposoitory.UserRepository;
import com.example.auth_service.request.LoginRequest;
import com.example.auth_service.request.SignupRequest;


@Service
public class AuthService {
	
	
	@Autowired
	private UserRepository userRepository;
	
	public User signupUser(SignupRequest signuprequest) {
		
		User user = new User();
		
		user.setUsername(signuprequest.getUsername());
		user.setName(signuprequest.getName());
		user.setMobile(signuprequest.getMobile());
		user.setEmail(signuprequest.getEmail());
		user.setPassword(signuprequest.getPassword());
		
		//save data in to database
		return userRepository.save(user);
		
	}
	
	public User loginUser(LoginRequest loginRequest) throws Exception {
		
		//optimise it by converting email or user name is repo to one
		Optional<User> dbuserOptional = userRepository.findByEmail(loginRequest.getUsername());
		Optional<User> dbuserOptional2 = userRepository.findByUsername(loginRequest.getUsername());
		
		if(dbuserOptional.isEmpty()) {
			throw new Exception("user not found");
		}
		User user = dbuserOptional.get();
		//System.out.println("DB Password: " + user.getPassword());
		//System.out.println("Request Password: " + loginRequest.getPassword());
		if(!user.getPassword().equals(loginRequest.getPassword())) {
			throw new Exception("password is incorrect");
		}
				
		return user;
	}

}
