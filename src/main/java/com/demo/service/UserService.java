package com.demo.service;

import org.springframework.stereotype.Service;

import com.demo.model.User;
import com.demo.repository.UserRepository;

@Service
public class UserService {
	private final UserRepository repo;

	public UserService(UserRepository repo) {
		this.repo = repo;
	}

	public User register(User u) {
		return repo.save(u);
	}

	public User findByUsername(String username) {
		return repo.findByUsername(username).orElse(null);
	}
}
