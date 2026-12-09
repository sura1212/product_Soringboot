package com.example.studeDem.DAO;
import java.util.*;

import org.springframework.stereotype.Component;

import com.example.studeDem.Model.StudentEntity;
import com.example.studeDem.Reponsitoty.StudentReponsitoty;

@Component 
public class StudentDAO {
    private  StudentReponsitoty repositoty ;

   public  StudentDAO( StudentReponsitoty repositoty){
    this.repositoty=repositoty;
   }
   //insert a new elec
   public  StudentEntity savaStudent(StudentEntity student){
     return repositoty.save(student);
   }
   //all student info dislpay
   public List<StudentEntity>getAllStudent(){
    return repositoty.findAll();

   }
   //get info by id
   public StudentEntity getStudentId(int id){
    return repositoty.findById(id).get();

   }
   //deleteBy id
   public  void getStudentDelecteId(int id){
     repositoty.deleteById(id);
   }
   //updata the value by id
   public  StudentEntity updataStudent(int id,StudentEntity student){
    StudentEntity oldData=repositoty.findById(id).orElseThrow();
    oldData.setName(student.getName());
    oldData.setDep(student.getDep());
    oldData.setAge(student.getAge());
    return repositoty.save(oldData);
   }
}
