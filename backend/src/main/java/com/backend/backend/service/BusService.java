package com.backend.backend.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.backend.backend.model.BusModel;
import com.backend.backend.repository.BusRepository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

@Service
public class BusService {
	
	@Autowired
	private BusRepository busRepository;

	public List<BusModel> findAll() {
		return busRepository.findAll();
	}
	
    public Optional<BusModel> findById(Integer id) {
        return busRepository.findById(id);
    }
    
    public Page<BusModel> findAll(Pageable pageable) {
        return busRepository.findAll(pageable);
    }

}
