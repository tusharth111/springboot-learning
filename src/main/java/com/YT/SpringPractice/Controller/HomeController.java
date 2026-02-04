package com.YT.SpringPractice.Controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;


/***
 Developer Name : Tushar Thakur
 Developer Contact : tusharth111@gmail.com
 Created on:  20 1/20/2026 11:37 AM
 Project Name : SpringPractice
 ***/

@RestController
public class HomeController {
    @RequestMapping("/")
    public String greet(){
        return "Welcome to the WebApp";
    }
    @RequestMapping("/about")
    public String about(){
        return "We handle HTTPS Requests";
    }
}
