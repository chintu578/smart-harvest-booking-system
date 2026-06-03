package com.krishna.smartharvest.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.krishna.smartharvest.entity.HarvestRequest;

public interface HarvestRequestRepository extends JpaRepository <HarvestRequest,Integer> {
    
}
