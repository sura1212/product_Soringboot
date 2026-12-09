package com.example.vehicleService.Service;

import org.springframework.stereotype.Service;

import com.example.vehicleService.DAO.VehicleDAO;
import com.example.vehicleService.Model.VehicleEntity;

@Service 
public class VehicleService {
    private VehicleDAO dao;
    public VehicleService(VehicleDAO dao){
        this.dao=dao;
    }
    public  VehicleEntity insert(VehicleEntity vehicle){
        return dao.insert(vehicle);
    }
}
