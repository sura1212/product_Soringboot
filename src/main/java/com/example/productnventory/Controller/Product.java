package com.example.productnventory.Controller;
import java.util.*;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.example.productnventory.Model.ProductEntity;
import com.example.productnventory.Service.ProuctService;

@RestController 
public class Product {
    public ProuctService service;
    public Product(ProuctService service){
        this.service=service;
    }
    @GetMapping("/a")
    public  String name(){
        return "pranay";
    }
    @PostMapping 
    public ProductEntity insert(ProductEntity product){
        return service.insert(product);
    }
    @GetMapping 
    public List<ProductEntity> show(){
        return  service.show();
    }
    @GetMapping("/b/{id}")
    public ProductEntity getById(int id){
        return  service.getById(id);
    }
   @PutMapping("/update/{id}")
    public ProductEntity update(
        @PathVariable int id,
        @RequestBody ProductEntity product) {

    return service.update(id, product);
    }
    @DeleteMapping 
    public String delete(int id){
        try {
            service.delete(id);
            return "delete";

        } catch (Exception e) {
            return "error"+e;
        }
    }
    
    
}
