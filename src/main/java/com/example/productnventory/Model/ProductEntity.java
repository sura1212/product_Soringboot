package com.example.productnventory.Model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity 
public class ProductEntity {
    @Id 
    private  int id;
    private String name;
    private String catrgory;
    private  String branad;
    private  double price;
    private  int quantity;
    private  String supplier_name;
    private  boolean avallability;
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
    public String getCatrgory() {
        return catrgory;
    }
    public void setCatrgory(String catrgory) {
        this.catrgory = catrgory;
    }
    public String getBranad() {
        return branad;
    }
    public void setBranad(String branad) {
        this.branad = branad;
    }
    public double getPrice() {
        return price;
    }
    public void setPrice(double price) {
        this.price = price;
    }
    public int getQuantity() {
        return quantity;
    }
    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }
    public String getSupplier_name() {
        return supplier_name;
    }
    public void setSupplier_name(String supplier_name) {
        this.supplier_name = supplier_name;
    }
    public boolean isAvallability() {
        return avallability;
    }
    public void setAvallability(boolean avallability) {
        this.avallability = avallability;
    }



    
}
