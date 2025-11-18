package com.example.demo.service;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
class DemoServiceTest {

    @Autowired
    private DemoService demoService;

    @Test
    void testGetMessage() {
        String message = demoService.getMessage();
        assertNotNull(message);
        assertEquals("Hello from DemoService!", message);
    }

    @Test
    void testGetGreetingWithName() {
        String greeting = demoService.getGreeting("John");
        assertNotNull(greeting);
        assertEquals("Hello, John!", greeting);
    }

    @Test
    void testGetGreetingWithNullName() {
        String greeting = demoService.getGreeting(null);
        assertNotNull(greeting);
        assertEquals("Hello, Guest!", greeting);
    }

    @Test
    void testGetGreetingWithEmptyName() {
        String greeting = demoService.getGreeting("");
        assertNotNull(greeting);
        assertEquals("Hello, Guest!", greeting);
    }

}
