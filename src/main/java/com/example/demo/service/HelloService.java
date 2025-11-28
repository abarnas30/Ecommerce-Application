package com.example.demo.service;

import org.springframework.stereotype.Service;
import com.example.demo.model.Greeting;

@Service
public class HelloService {
    public Greeting generateGreeting(String name) {
        return new Greeting("Hello, " + name + "!");
    }
}