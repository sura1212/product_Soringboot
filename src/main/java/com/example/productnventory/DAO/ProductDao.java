package com.example.productnventory.DAO;
import java.util.*;

import org.springframework.stereotype.Component;

import com.example.productnventory.Model.ProductEntity;
import com.example.productnventory.Reponsitory.ProductReponsitory;

@Component 
public class ProductDao {
    public ProductReponsitory reponsitory;
    public  ProductDao(ProductReponsitory reponsitory){
        this.reponsitory=reponsitory;
    }
    public  ProductEntity insert(ProductEntity product){
        return reponsitory.save(product);
    }
    public List<ProductEntity> show(){
        return  reponsitory.findAll();

    }
    public ProductEntity getById(int id){
        return  reponsitory.findById(id).get();
    }
     public  ProductEntity update(int id,ProductEntity product){
        ProductEntity oldDate=reponsitory.findById(id).orElseThrow();
        oldDate.setName(product.getName());
        oldDate.setCatrgory(product.getCatrgory());
        oldDate.setBranad(product.getBranad());
        oldDate.setPrice(product.getPrice());
        oldDate.setQuantity(product.getQuantity());
        oldDate.setSupplier_name(product.getSupplier_name());
        oldDate.setAvallability(product.isAvallability());
        return  reponsitory.save(oldDate);
    }
    public  void delete(int id){
         reponsitory.deleteById(id);
    }
    
    
}
