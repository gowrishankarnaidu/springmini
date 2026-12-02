package com.example.demo21.Model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity 
public class StudentEntity {
    @Id 
    int id;
    String name;
    String department;
    int age;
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
    public String getDepartment() {
        return department;
    }
    public void setDepartment(String department) {
        this.department = department;
    }
    public int getAge() {
        return age;
    }
    public void setAge(int age) {
        this.age = age;
    }

    
}
