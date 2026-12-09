package com.example.vehicleService.DAO;

import org.springframework.stereotype.Component;

import com.example.vehicleService.Model.VehicleEntity;
import com.example.vehicleService.Reponsitory.VehicleReponsitory;

@Component 
public class VehicleDAO {
    private VehicleReponsitory reponsitory;
    public VehicleDAO(VehicleReponsitory reponsitory){
        this.reponsitory=reponsitory;
    }
    public VehicleEntity insert(VehicleEntity vehicle){
        return  reponsitory.save(vehicle);
    }
    
}
