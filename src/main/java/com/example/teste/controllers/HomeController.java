package com.example.teste.controllers;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HomeController {

    @GetMapping("/home")
    public String sayHello() {
        return "Hello, Welcome to API Programming WEB - FATEC!";
    }
}