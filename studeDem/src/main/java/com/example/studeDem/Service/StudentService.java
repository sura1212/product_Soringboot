package com.example.studeDem.Service;
import java.util.*;

import org.springframework.stereotype.Service;

import com.example.studeDem.DAO.StudentDAO;
import com.example.studeDem.Model.StudentEntity;

@Service 
public class StudentService {

    private final StudentDAO dao;
    public StudentService(StudentDAO dao){
        this.dao=dao;
    }
    public StudentEntity addStudent(StudentEntity student){
        return dao.savaStudent(student);
    }
    public List<StudentEntity> getAllStudent(){
        return dao.getAllStudent();
    }
    public StudentEntity getStudById(int id){
        return  dao.getStudentId(id);
    }
    public void getStudentDelecteId(int id){
        dao.getStudentDelecteId(id);
    }
    public  StudentEntity updataStudent(int id , StudentEntity student){
        return dao.updataStudent(id, student);

    }
}
