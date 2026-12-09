package com.example.studeDem.Controller;

import java.util.List;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.studeDem.Model.StudentEntity;
import com.example.studeDem.Service.StudentService;
import org.springframework.web.bind.annotation.PutMapping;

@CrossOrigin (origins = "*")
@RestController 
@RequestMapping ("/studentController")
public class studentController {
    public  StudentService service;
    public  studentController(StudentService service){
        this.service=service;
    }
    @GetMapping("/info")
    public  String info(){
        return "hell";
    }
    //add the elem
    @PostMapping("/student")
    public StudentEntity data(@RequestBody  StudentEntity student ){
        return service.addStudent(student);

    }//select *from table_name
    @GetMapping("/getAllinfo")
    public  List<StudentEntity> getSude(){
        return service.getAllStudent();

    }
    //get by id
    @GetMapping("/getit/{id}")
    public StudentEntity getById(@PathVariable int id){
        return service.getStudById(id);
    }
    // delete
    @DeleteMapping({"/deleteid/{id}", "/delecteid/{id}"})
    public String getStudentDelecteId(@PathVariable  int id){
        try {
             service.getStudentDelecteId(id);
             return "delecte info";
            
        } catch (Exception e) {
            return "error!!!";
        }
            
      
       
    }// updata
    @PutMapping("/updata/{id}")
    public StudentEntity updataStudent(@PathVariable int id,
        @RequestBody StudentEntity student){
           return service.updataStudent(id, student); 
        }
    
}
