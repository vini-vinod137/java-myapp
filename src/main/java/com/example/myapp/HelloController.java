package com.example.myapp;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloController {

    @GetMapping("/")
    public String home() {
        return "Hello Vinod! My First Java Application is Running!";
    }

    @GetMapping("/hello")
    public String hello() {
        return "Welcome to My Java DevOps CI/CD Project!";
    }
}
