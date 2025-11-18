package com.example.demo.service;

import org.springframework.stereotype.Service;

@Service
public class DemoService {

    public String getMessage() {
        return "Hello from DemoService!";
    }

    public String getGreeting(String name) {
        if (name == null || name.trim().isEmpty()) {
            return "Hello, Guest!";
        }
        return "Hello, " + name + "!";
    }

}
