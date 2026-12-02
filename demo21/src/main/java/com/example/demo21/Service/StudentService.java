package com.example.demo21.Service;

import org.springframework.stereotype.Service;

import com.example.demo21.DAO.StudentDAO;
import com.example.demo21.Model.StudentEntity;
@Service 
public class StudentService {
    private final StudentDAO dao;
    public StudentService(StudentDAO dao){
        this.dao=dao;
    }
    public StudentEntity addStudent(StudentEntity student){
        return dao.saveStudent(student);
    }
}