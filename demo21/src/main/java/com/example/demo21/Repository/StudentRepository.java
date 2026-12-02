package com.example.demo21.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.demo21.Model.StudentEntity;

public interface StudentRepository extends JpaRepository<StudentEntity,Integer>{

    
}
