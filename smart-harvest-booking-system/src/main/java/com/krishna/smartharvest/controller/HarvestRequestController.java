package com.krishna.smartharvest.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import java.util.*;
import com.krishna.smartharvest.entity.HarvestRequest;
import com.krishna.smartharvest.repository.HarvestRequestRepository;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;


@RestController
@RequestMapping("/api/harvest")
public class HarvestRequestController {
    
    @Autowired
    private HarvestRequestRepository harvestRequestRepository;

    @GetMapping
    public List<HarvestRequest> getAllRequests() {
    return harvestRequestRepository.findAll();
    }
    

   @PostMapping
   public HarvestRequest addHarvestRequest(@RequestBody HarvestRequest harvestRequest){
    return harvestRequestRepository.save(harvestRequest);
}
@GetMapping("/{id}")
public HarvestRequest getHarvestRequestById(@PathVariable("id") Integer id){
    return harvestRequestRepository.findById((id)).orElse(null);
}


@PutMapping("/{id}")
    public HarvestRequest updateRequest(@PathVariable Integer id,
                                        @RequestBody HarvestRequest updatedRequest) {

        HarvestRequest request =
                harvestRequestRepository.findById(id).orElse(null);

        if (request != null) {
            request.setFarmer(updatedRequest.getFarmer());
            request.setMachine(updatedRequest.getMachine());
            request.setField_area(updatedRequest.getField_area());
            request.setSoil_type(updatedRequest.getSoil_type());
            request.setCrop_type(updatedRequest.getCrop_type());
            request.setHarvest_date(updatedRequest.getHarvest_date());
            request.setLocation(updatedRequest.getLocation());
            request.setStatus(updatedRequest.getStatus());

            return harvestRequestRepository.save(request);
        }

        return null;
    }


    @DeleteMapping("/{id}")
    public void deleteRequest(@PathVariable Integer id) {
        harvestRequestRepository.deleteById(id);
    }
}
