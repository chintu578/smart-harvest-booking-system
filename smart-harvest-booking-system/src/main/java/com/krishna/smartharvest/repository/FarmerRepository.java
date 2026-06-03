package com.krishna.smartharvest.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.krishna.smartharvest.entity.Farmer;

public interface FarmerRepository extends JpaRepository <Farmer, Integer> {
    
}
