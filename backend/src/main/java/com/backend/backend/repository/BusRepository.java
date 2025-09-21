package com.backend.backend.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.backend.backend.model.BusModel;

public interface BusRepository extends JpaRepository<BusModel, Integer> {

}
