package com.example.demo.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.Repositary.StudentRepository;
import com.example.demo.entity.Student; 

@Service
public class StudentService {

    @Autowired
    StudentRepository studentRepository; 

    public void saveStudentData(Student student) {
        studentRepository.save(student);
    }
    public List<Student> getStudentdetails(){
        return studentRepository.findAll();
    }

    
}