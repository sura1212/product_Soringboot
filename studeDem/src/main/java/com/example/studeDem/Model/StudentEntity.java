package com.example.studeDem.Model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity 
public class StudentEntity {
    @Id 
    private  int id;

    private String name;
    private String dep;
    private int age;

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
    public String getDep() {
        return dep;
    }
    public void setDep(String dep) {
        this.dep = dep;
    }
    public int getAge() {
        return age;
    }
    public void setAge(int age) {
        this.age = age;
    }
   
    
}
