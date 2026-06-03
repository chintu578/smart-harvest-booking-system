package com.krishna.smartharvest.controller;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.PathVariable;
import com.krishna.smartharvest.entity.Machine;
import com.krishna.smartharvest.repository.MachineRepository;

@RestController
@RequestMapping("/api/machine")
public class MachineController {
   
    @Autowired
    private MachineRepository machineRepository;

    @GetMapping
    public List<Machine> getAllMachines(){
        return machineRepository.findAll();
    }


    @PostMapping
    public Machine addMachine(Machine machine){
        return machineRepository.save(machine);
    }
    @GetMapping("/{id}")
    public Machine getMachineById(@PathVariable("id") Integer id){
        return machineRepository.findById((id)).orElse(null);
    }


     @PutMapping("/{id}")
    public Machine updateMachine(@PathVariable Integer id,
                                 @RequestBody Machine updatedMachine) {

        Machine machine = machineRepository.findById(id).orElse(null);

        if (machine != null) {
            machine.setMachine_name(updatedMachine.getMachine_name());
            machine.setMachine_type(updatedMachine.getMachine_type());
            machine.setAvailability(updatedMachine.getAvailability());
            machine.setCost_per_hour(updatedMachine.getCost_per_hour());

            return machineRepository.save(machine);
        }

        return null;
    }

    @DeleteMapping("/{id}")
    public void deleteMachine(@PathVariable Integer id){
        machineRepository.deleteById(id);
    }
}
