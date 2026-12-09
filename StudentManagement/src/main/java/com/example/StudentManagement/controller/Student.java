package com.example.StudentManagement.controller;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController 
public class Student {
    @GetMapping("/inf")
   public  String info(){
    return "dislpay of student";
   }
   @GetMapping ("/id")
   public int id(){
    return 101;
   }
   @PostMapping 
   public String  Students(){
    return "dislpay info";
   }
   @PutMapping 
   public  String updata(){
    return "updata";
   }
   @DeleteMapping 
   public  String Delete(){
    return "delete";
   }
}
