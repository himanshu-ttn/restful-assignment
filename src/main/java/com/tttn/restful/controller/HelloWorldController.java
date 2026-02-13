package com.tttn.restful.controller;

import org.apache.catalina.User;
import org.springframework.http.RequestEntity;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
public class HelloWorldController {

//ques1: Create a simple REST ful service in Spring Boot which returns the Response "Welcome to spring boot".
    @GetMapping("/")
    public String helloWorld(){
        return "Welcome to spring boot";
    }

}
