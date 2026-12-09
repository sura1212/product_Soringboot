package com.example.studeDem.Reponsitoty;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.studeDem.Model.StudentEntity;

public interface StudentReponsitoty  extends JpaRepository<StudentEntity,Integer>{

}