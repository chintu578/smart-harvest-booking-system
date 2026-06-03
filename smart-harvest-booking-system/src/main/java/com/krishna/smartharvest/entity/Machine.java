package com.krishna.smartharvest.entity;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
 

@Entity
@Table(name="machine")
public class Machine {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer machine_id;

    public Integer getMachine_id() {
        return machine_id;
    }

    public void setMachine_id(Integer machine_id) {
        this.machine_id = machine_id;
    }

    private String machine_name;
    private String machine_type;
    private String availability;
    private Integer cost_per_hour;

    public Machine() {
    }

    public Machine(String machine_name, String machine_type,
                   String availability, Integer cost_per_hour) {
        this.machine_name = machine_name;
        this.machine_type = machine_type;
        this.availability = availability;
        this.cost_per_hour = cost_per_hour;
    }

    public String getMachine_name() {
        return machine_name;
    }

    public void setMachine_name(String machine_name) {
        this.machine_name = machine_name;
    }

    public String getMachine_type() {
        return machine_type;
    }

    public void setMachine_type(String machine_type) {
        this.machine_type = machine_type;
    }

    public String getAvailability() {
        return availability;
    }

    public void setAvailability(String availability) {
        this.availability = availability;
    }

    public Integer getCost_per_hour() {
        return cost_per_hour;
    }

    public void setCost_per_hour(Integer cost_per_hour) {
        this.cost_per_hour = cost_per_hour;
    }

     

}
