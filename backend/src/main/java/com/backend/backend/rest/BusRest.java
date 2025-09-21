package com.backend.backend.rest;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;

import org.springframework.web.bind.annotation.PathVariable;

import com.backend.backend.model.BusModel;
import com.backend.backend.service.BusService;

@RestController
@RequestMapping("/bus")
@CrossOrigin(origins = "http://localhost:3000")
public class BusRest {
	
	@Autowired
	private BusService busService;
    
    @GetMapping
    public ResponseEntity<List<BusModel>> getAllBuses() {
        return ResponseEntity.ok(busService.findAll());
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<BusModel> getBusById(@PathVariable Integer id) {
        return busService.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }
    
    @GetMapping("/page")
    public ResponseEntity<Page<BusModel>> getBusesPage(
            @RequestParam(defaultValue = "0") int page, 
            @RequestParam(defaultValue = "5") int size    
    ) {
        Pageable pageable = PageRequest.of(page, size);
        return ResponseEntity.ok(busService.findAll(pageable));
    }
	

}
