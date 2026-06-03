package com.krishna.smartharvest.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Table;
import jakarta.persistence.Id;

@Entity
@Table(name="farmer")
public class Farmer {
  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)   
  private int farmer_id;  
  private String farmername;
  private String phone;
  private String village;
  public Farmer(){

  }
  public Farmer(String farmername,String phone,String village){
    
    this.farmername=farmername;
    this.phone=phone;
    this.village=village;
  }
  public int getFarmer_id() {
    return farmer_id;
  }
  public void setFarmer_id(int farmer_id) {
    this.farmer_id = farmer_id;
  }
  public String getFarmername() {
    return farmername;
  }
  public void setFarmername(String farmername) {
    this.farmername = farmername;
  }
  public String getPhone() {
    return phone;
  }
  public void setPhone(String phone) {
    this.phone = phone;
  }
  public String getVillage() {
    return village;
  }
  public void setVillage(String village) {
    this.village = village;
  }

}
