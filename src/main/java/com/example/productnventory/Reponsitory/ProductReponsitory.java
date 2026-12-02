package com.example.productnventory.Reponsitory;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Component;

import com.example.productnventory.Model.ProductEntity;


public interface ProductReponsitory extends JpaRepository<ProductEntity,Integer> {

    
} 
