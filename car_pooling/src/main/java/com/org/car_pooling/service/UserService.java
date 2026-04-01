package com.org.car_pooling.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.org.car_pooling.dto.LoginRequest;
import com.org.car_pooling.entity.User;
import com.org.car_pooling.repo.UserRepo;

@Service
public class UserService {

	@Autowired
	private UserRepo userRepo;
	
	public User register(User u) {
		return userRepo.save(u);
	}
	
	public User getUser(Long id) {
		return userRepo.findById(id).orElseThrow(()->new RuntimeException("User not found"));
	}
	
	public User login(LoginRequest request) {
		User user=userRepo.findByEmail(request.getEmail()).orElseThrow(()->new RuntimeException("Invalid email"));
		
		if(!(user.getPassword().equals(request.getPassword()))) {
			throw new RuntimeException("Invalid password");
		}
		
		return user;
		
	}
}
