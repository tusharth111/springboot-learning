package com.example.demo.Student;

import org.springframework.stereotype.Component;

import java.time.LocalDate;
import java.time.Month;
import java.util.List;

/***
 Developer Name : Tushar Thakur
 Developer Contact : tusharth111@gmail.com
 Created on:  15 1/15/2026 2:03 PM
 Project Name : demo
 ***/
//this is the business logic layer of the architecture
@Component
public class StudentService {
    public List<Student> getStudent(){
        return List.of(
                new Student(
                        1L,
                        "Tushar",
                        "tushar111@gmail.com",
                        LocalDate.of(2004, Month.OCTOBER,15),
                        21
                )
        );
    }
}
