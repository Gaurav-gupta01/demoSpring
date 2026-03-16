package com.example.demo.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class getStudentDetails {
    String studentName;
    String studentRoll;
    String studentClass;
    String studentGender;
    String studentAddress;


    @Override
    public String toString() {
        return "Student Info: [" +
               "Name='" + studentName + '\'' +
               ", Roll='" + studentRoll + '\'' +
               ", Class='" + studentClass + '\'' +
               ", Gender='" + studentGender + '\'' +
               ", Address='" + studentAddress + '\'' +
               ']';
    }
}