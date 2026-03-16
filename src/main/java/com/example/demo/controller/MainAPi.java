package com.example.demo.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.dto.getStudentDetails;
import com.example.demo.entity.Student; 
import com.example.demo.service.StudentService;


@RestController
public class MainAPi {

    @Autowired
    StudentService studentService; 

    @GetMapping("/StudentDetails")
    public getStudentDetails getStudentDetails() {
        getStudentDetails studentDetails = new getStudentDetails();
        studentDetails.setStudentName("Gaurav");
        studentDetails.setStudentRoll("12345");
        studentDetails.setStudentClass("SYBCA");
        studentDetails.setStudentGender("Male");
        studentDetails.setStudentAddress("VASCO");
        return studentDetails;
    }

    @PostMapping("/savestudent")
    public String postMethodName(@RequestBody Student entity) {
        
        studentService.saveStudentData(entity);
        // System.out.println("Received: " + entity.getStudentName());
        return "Success";
    }

    public List<Student> getStudentService() {
        return studentService.getStudentdetails();
    }
    @GetMapping("getStudentDetails")
    public List<Student>getStudentDetails1() {
        return studentService.getStudentdetails();
    }
    
}