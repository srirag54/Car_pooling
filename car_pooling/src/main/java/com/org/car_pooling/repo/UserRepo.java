package com.org.car_pooling.repo;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.org.car_pooling.entity.User;

public interface UserRepo extends JpaRepository<User, Long> {

	Optional<User> findByEmail(String email);
}
