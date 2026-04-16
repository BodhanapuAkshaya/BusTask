package com.demo.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.demo.exception.ResourceNotFoundException;
import com.demo.model.Route;
import com.demo.repository.RouteRepository;

@Service
public class RouteService {
	private final RouteRepository repo;

	public RouteService(RouteRepository repo) {
		this.repo = repo;
	}

	public List<Route> listAll() {
		return repo.findAll();
	}

	public Route get(Long id) {
		return repo.findById(id).orElseThrow(() -> new ResourceNotFoundException("Route not found"));
	}

	public Route save(Route route) {
		return repo.save(route);
	}

	public void delete(Long id) {
		repo.deleteById(id);
	}
}
