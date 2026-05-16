package com.example.auth_service.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.auth_service.entity.User;
import com.example.auth_service.reposoitory.UserRepository;
import com.example.auth_service.request.LoginRequest;
import com.example.auth_service.request.SignupRequest;
import com.example.auth_service.service.AuthService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

@CrossOrigin(origins = "http://localhost:4000")
@RestController
@RequestMapping("/auth/api")
public class AuthController {
	
	@Autowired
	private AuthService authService;
	
	@PostMapping("/create-account")
	public ResponseEntity<?> createAccount(@RequestBody SignupRequest signupRequest) {
		//TODO: process POST request
		
		User user = authService.signupUser(signupRequest);
		
		return ResponseEntity.status(HttpStatus.OK).body(user);
	}
	
	@PostMapping("/login")
	public ResponseEntity<?> login(@RequestBody LoginRequest loginRequest) throws Exception {
		//TODO: process POST request
		
		User user = authService.loginUser(loginRequest);
		
		return ResponseEntity.status(HttpStatus.OK).body(user);
	}
	
	@ExceptionHandler(Exception.class)
	public ResponseEntity<?> handleException(Exception ex){
		
		return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(ex.getMessage());
		
	}
	
	
	

}
