package com.example.vehicleService.Reponsitory;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.vehicleService.Model.VehicleEntity;

public interface VehicleReponsitory extends JpaRepository<VehicleEntity,Integer> {

    
}
