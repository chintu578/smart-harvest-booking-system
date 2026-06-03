package com.krishna.smartharvest.controller;

import java.util.List;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.PathVariable;
import com.krishna.smartharvest.entity.Farmer;
import com.krishna.smartharvest.repository.FarmerRepository;
import org.springframework.web.bind.annotation.RequestParam;


@RestController
@RequestMapping("/api/farmer")
public class FarmerController {
    
@Autowired
private FarmerRepository farmerRepository;

@GetMapping
    public List<Farmer> getAllFarmers() {
        return farmerRepository.findAll();
    }
@PostMapping
public Farmer addFarmer(@RequestBody Farmer farmer){
    return farmerRepository.save(farmer);
}
@GetMapping("/{id}")
public Farmer getFarmerById(@PathVariable("id") Integer id) {
    return farmerRepository.findById((id)).orElse(null);
    
}

@PutMapping("/{id}")
public Farmer updateFarmer(@PathVariable Integer id,
                           @RequestBody Farmer updatedFarmer) {

    Farmer farmer = farmerRepository.findById(id).orElse(null);

    if (farmer != null) {
        farmer.setFarmername(updatedFarmer.getFarmername());
        farmer.setPhone(updatedFarmer.getPhone());
        farmer.setVillage(updatedFarmer.getVillage());

        return farmerRepository.save(farmer);
    }

    return null;
}


@DeleteMapping("/{id}")
public void deleteFarmer(@PathVariable Integer id) {
    farmerRepository.deleteById(id);
}

}
