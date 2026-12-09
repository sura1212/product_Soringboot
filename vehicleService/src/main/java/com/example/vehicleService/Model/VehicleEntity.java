package com.example.vehicleService.Model;

import java.security.PrivateKey;
import java.time.LocalDate;

import jakarta.persistence.Entity;

@Entity 
public class VehicleEntity {
    private int id;
    private String name;
    private String phone;
    private String vehicleNo;
    private String vehiclemode;
    private String servicetype;
    private String servicecharge;
    private LocalDate date;
    private String servicestatus;
    public int getId() {
        return id;
    }
    public void setId(int id) {
        this.id = id;
    }
    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }
    public String getPhone() {
        return phone;
    }
    public void setPhone(String phone) {
        this.phone = phone;
    }
    public String getVehicleNo() {
        return vehicleNo;
    }
    public void setVehicleNo(String vehicleNo) {
        this.vehicleNo = vehicleNo;
    }
    public String getVehiclemode() {
        return vehiclemode;
    }
    public void setVehiclemode(String vehiclemode) {
        this.vehiclemode = vehiclemode;
    }
    public String getServicetype() {
        return servicetype;
    }
    public void setServicetype(String servicetype) {
        this.servicetype = servicetype;
    }
    public String getServicecharge() {
        return servicecharge;
    }
    public void setServicecharge(String servicecharge) {
        this.servicecharge = servicecharge;
    }
    public LocalDate getDate() {
        return date;
    }
    public void setDate(LocalDate date) {
        this.date = date;
    }
    public String getServicestatus() {
        return servicestatus;
    }
    public void setServicestatus(String servicestatus) {
        this.servicestatus = servicestatus;
    }
    
    
}
