package com.org.car_pooling.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.org.car_pooling.dto.LoginRequest;
import com.org.car_pooling.entity.User;
import com.org.car_pooling.service.UserService;
@CrossOrigin(origins = "http://localhost:3000")

@RestController
@RequestMapping("/users")
public class UserController {

	@Autowired
	UserService userservice;
	
	@PostMapping("/register")
	public User register(@RequestBody User user) {
		return userservice.register(user);
	}
	
	@PostMapping("/login")
	public User login(@RequestBody LoginRequest request) {
		return userservice.login(request);
	}
	
	@GetMapping("/{id}")
	public User getMapping(@PathVariable Long id) {
		return userservice.getUser(id);	
	}
}
