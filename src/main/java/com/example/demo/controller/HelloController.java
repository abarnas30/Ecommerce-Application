package com.example.demo.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import com.example.demo.model.Greeting;
import com.example.demo.service.HelloService;

@RestController
public class HelloController {
    
    private final HelloService helloService;

    public HelloController(HelloService helloService) {
        this.helloService = helloService;
    }

    @GetMapping("/greeting")
    public Greeting getGreeting() {
        return helloService.generateGreeting("World");
    }
}