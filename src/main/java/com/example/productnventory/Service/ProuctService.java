package com.example.productnventory.Service;
import java.util.*;

import org.springframework.stereotype.Service;

import com.example.productnventory.DAO.ProductDao;
import com.example.productnventory.Model.ProductEntity;

@Service 
public class ProuctService {
    public  ProductDao dao;
    public  ProuctService(ProductDao dao){
        this.dao=dao;
    }
    public ProductEntity insert(ProductEntity product){
        return dao.insert(product);
    }
    public List<ProductEntity> show(){
        return dao.show();

    }
    public ProductEntity getById(int id){
        return  dao.getById(id);
    }
    public  ProductEntity  update(int id,ProductEntity product){
        return  dao.update(id, product);
    }
    public  void delete(int id){
        dao.delete(id);
    }
   
}
