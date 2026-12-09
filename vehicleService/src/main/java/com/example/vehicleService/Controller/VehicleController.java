package com.example.vehicleService.Controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.example.vehicleService.Model.VehicleEntity;
import com.example.vehicleService.Service.VehicleService;

@RestController 
public class VehicleController {
    private VehicleService service;
    public VehicleController(VehicleService service){
        this.service=service;
    }
    @GetMapping 
    public String name(){
        return "sai";
    }
    @PostMapping("/insert")
    public VehicleEntity insert(@RequestBody  VehicleEntity vehicle){
        return service.insert(vehicle);
    }
    
}
