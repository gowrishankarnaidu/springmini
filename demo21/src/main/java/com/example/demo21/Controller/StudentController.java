package com.example.demo21.Controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo21.Model.StudentEntity;
import com.example.demo21.Service.StudentService;

@RestController
public class StudentController {
    public final StudentService service;
    public StudentController(StudentService service){
            this.service=service;
    } 
    @GetMapping
    public String name() {
        return "Hello world";
    }

    @PostMapping
    public StudentEntity addStudent(@RequestBody StudentEntity name) {
        return service.addStudent(name);
    }
}