package com.vishal.placement.controller;

import com.vishal.placement.entity.Student;
import com.vishal.placement.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/students")
public class StudentController {

    @Autowired
    private StudentService studentService;

    // 1. Test API
    @GetMapping("/test")
    public String test() {
        return "Student Controller Working Successfully!";
    }

    // 2. Dynamic Add Student via URL
    @GetMapping("/add")
    public String addStudent(
            @RequestParam(defaultValue = "Vishal Singh") String name,
            @RequestParam(defaultValue = "vishal@gmail.com") String email,
            @RequestParam(defaultValue = "CSE") String branch,
            @RequestParam(defaultValue = "8.5") Double cgpa,
            @RequestParam(defaultValue = "Java, Spring Boot") String skills) {

        Student student = new Student();
        student.setFullName(name);
        student.setEmail(email);
        student.setPassword("123456");
        student.setPhone("9876543210");
        student.setBranch(branch);
        student.setCgpa(cgpa);
        student.setPassingYear(2027);
        student.setSkills(skills);

        studentService.saveStudent(student);
        return "Student " + name + " Saved Successfully!";
    }

    // 3. Get All Students
    @GetMapping("/all")
    public List<Student> getAllStudents() {
        return studentService.getAllStudents();
    }

    // 4. Get Student By ID
    @GetMapping("/get/{id}")
    public Student getStudentById(@PathVariable Long id) {
        return studentService.getStudentById(id);
    }

    // 5. Delete Student (Fixed Type Mismatch)
    @GetMapping("/delete/{id}")
    public String deleteStudent(@PathVariable Long id) {
        boolean isDeleted = Boolean.parseBoolean(studentService.deleteStudent(id)); // Yeh boolean return karega
        if (isDeleted) {
            return "Student Deleted Successfully!"; // Yeh String return karega
        } else {
            return "Student Not Found!";
        }
    }

    // 6. Standard POST API for Postman
    @PostMapping("/register")
    public Student registerStudent(@RequestBody Student student) {
        return studentService.saveStudent(student);
    }
}