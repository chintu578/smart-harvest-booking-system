package com.krishna.smartharvest.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.krishna.smartharvest.entity.Machine;

public interface MachineRepository extends JpaRepository <Machine, Integer> {
    
}
