package com.demo.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.demo.exception.ResourceNotFoundException;
import com.demo.model.Feedback;
import com.demo.repository.BusRepository;
import com.demo.repository.FeedbackRepository;

@Service
public class FeedbackService {
	private final FeedbackRepository repo;
	private final BusRepository busRepo;

	public FeedbackService(FeedbackRepository repo, BusRepository busRepo) {
		this.repo = repo;
		this.busRepo = busRepo;
	}

	public List<Feedback> listAll() {
		return repo.findAll();
	}

	public Feedback submit(Feedback f) {
		busRepo.findById(f.getBus().getBusId()).orElseThrow(() -> new ResourceNotFoundException("Bus not found"));
		return repo.save(f);
	}
	
	 // save feedback
    public void save(Feedback feedback) {
        repo.save(feedback);
    }

    public void delete(Long id) {
        repo.deleteById(id);
    }

}