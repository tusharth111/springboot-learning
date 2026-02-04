package com.YT.SpringPractice.Controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/***
 Developer Name : Tushar Thakur
 Developer Contact : tusharth111@gmail.com
 Created on:  29 1/29/2026 8:53 PM
 Project Name : SpringPractice
 ***/
@RestController
public class LoginController {
    @GetMapping("/Login")
    public String login(){
        return "Login page..";
    }
}
