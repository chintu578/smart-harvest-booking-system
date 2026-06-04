package com.krishna.smartharvest.entity;

import java.time.LocalDate;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name="harvest_requests")
public class HarvestRequest {

  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private int request_id;
  
  @ManyToOne
 @JoinColumn(name = "farmer_id")
 private Farmer farmer;

  @ManyToOne
  @JoinColumn(name = "machine_id")
  private Machine machine;
  private float field_area;
  private String soil_type;
  private String crop_type;
  private LocalDate harvest_date;
  private String location;
  private String status;
  public HarvestRequest(){

  }
  public HarvestRequest(Farmer farmer,Machine machine,float field_area,String soil_type,String crop_type,LocalDate harvest_date,String location,String status){
       this.farmer=farmer;
       this.machine = machine;
       this.field_area=field_area;
       this.soil_type=soil_type;
       this.crop_type=crop_type;
       this.harvest_date=harvest_date;
       this.location=location;
       this.status=status;
  }
  public int getRequest_id() {
    return request_id;
  }
  public void setRequest_id(int request_id) {
    this.request_id = request_id;
  }
  public Farmer getFarmer() {
    return farmer;
}

public void setFarmer(Farmer farmer) {
    this.farmer = farmer;
}

public Machine getMachine() {
    return machine;
}

public void setMachine(Machine machine) {
    this.machine = machine;
}
  public float getField_area() {
    return field_area;
  }
  public void setField_area(float field_area) {
    this.field_area = field_area;
  }
  public String getSoil_type() {
    return soil_type;
  }
  public void setSoil_type(String soil_type) {
    this.soil_type = soil_type;
  }
  public String getCrop_type() {
    return crop_type;
  }
  public void setCrop_type(String crop_type) {
    this.crop_type = crop_type;
  }
  public LocalDate getHarvest_date() {
    return harvest_date;
  }
  public void setHarvest_date(LocalDate harvest_date) {
    this.harvest_date = harvest_date;
  }
  public String getLocation() {
    return location;
  }
  public void setLocation(String location) {
    this.location = location;
  }
  public String getStatus() {
    return status;
  }
  public void setStatus(String status) {
    this.status = status;
  }
}
