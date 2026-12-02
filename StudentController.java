package com.college.student.controller;

import java.util.ArrayList;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.college.student.model.Student;

@RestController
@RequestMapping("/api/students")
public class StudentController {

    ArrayList<Student> students = new ArrayList<>();

    @GetMapping
    public ArrayList<Student> getAllStudents() {
        return students;
    }

    @GetMapping("/{id}")
    public Object getStudentById(@PathVariable int id) {

        for (Student s : students) {
            if (s.getStudentId() == id) {
                return s;
            }
        }

        return "Student not found";
    }

    @GetMapping("/department")
    public ArrayList<Student> getStudentsByDepartment(
            @RequestParam String name) {

        ArrayList<Student> result = new ArrayList<>();

        for (Student s : students) {
            if (s.getDepartment().equalsIgnoreCase(name)) {
                result.add(s);
            }
        }

        return result;
    }

    @GetMapping("/search")
    public ArrayList<Student> searchStudent(
            @RequestParam String name) {

        ArrayList<Student> result = new ArrayList<>();

        for (Student s : students) {
            if (s.getStudentName().equalsIgnoreCase(name)) {
                result.add(s);
            }
        }

        return result;
    }

    @GetMapping("/filter")
    public ArrayList<Student> filterStudents(
            @RequestParam double minMarks) {

        ArrayList<Student> result = new ArrayList<>();

        for (Student s : students) {
            if (s.getMarks() > minMarks) {
                result.add(s);
            }
        }

        return result;
    }

    @PostMapping
    public String addStudent(@RequestBody Student student) {

        for (Student s : students) {
            if (s.getStudentId() == student.getStudentId()) {
                return "Student ID already exists";
            }
        }

        students.add(student);

        return "Student added successfully";
    }

    @PutMapping("/{id}")
    public String updateStudent(
            @PathVariable int id,
            @RequestBody Student updatedStudent) {

        for (Student s : students) {

            if (s.getStudentId() == id) {

                s.setStudentName(updatedStudent.getStudentName());
                s.setAge(updatedStudent.getAge());
                s.setGender(updatedStudent.getGender());
                s.setDepartment(updatedStudent.getDepartment());
                s.setEmail(updatedStudent.getEmail());
                s.setMarks(updatedStudent.getMarks());

                return "Student updated successfully";
            }
        }

        return "Student not found";
    }

    @DeleteMapping("/{id}")
    public String deleteStudent(@PathVariable int id) {

        for (Student s : students) {

            if (s.getStudentId() == id) {
                students.remove(s);
                return "Student deleted successfully";
            }
        }

        return "Student not found";
    }

    @GetMapping("/count")
    public int countStudents() {
        return students.size();
    }

    @GetMapping("/above90")
    public ArrayList<Student> getStudentsAbove90() {

        ArrayList<Student> result = new ArrayList<>();

        for (Student s : students) {
            if (s.getMarks() > 90) {
                result.add(s);
            }
        }

        return result;
    }

    @GetMapping("/department-gender")
    public ArrayList<Student> searchByDepartmentAndGender(
            @RequestParam String department,
            @RequestParam String gender) {

        ArrayList<Student> result = new ArrayList<>();

        for (Student s : students) {
            if (s.getDepartment().equalsIgnoreCase(department)
                    && s.getGender().equalsIgnoreCase(gender)) {
                result.add(s);
            }
        }

        return result;
    }

    @GetMapping("/topper")
    public Object getTopper() {

        if (students.isEmpty()) {
            return "No students available";
        }

        Student topper = students.get(0);

        for (Student s : students) {
            if (s.getMarks() > topper.getMarks()) {
                topper = s;
            }
        }

        return topper;
    }

    @GetMapping("/average")
    public double getAverageMarks() {

        if (students.isEmpty()) {
            return 0;
        }

        double total = 0;

        for (Student s : students) {
            total += s.getMarks();
        }

        return total / students.size();
    }
}