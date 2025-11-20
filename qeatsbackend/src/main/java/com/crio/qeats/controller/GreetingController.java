package com.crio.qeats.controller;

import java.util.concurrent.atomic.AtomicLong;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

public class GreetingController {


    // File: src/main/java/com/example/restservice/GreetingController.java
    public static final String template = "Hello, %s";
    public static AtomicLong counter = new AtomicLong();

    @GetMapping("/greeting")
    public Greeting greeting(@RequestParam(value = "name", defaultValue = "World") String name) {
        System.out.println("Learn By Doing");
        return new Greeting(counter.incrementAndGet(), String.format(template, name));

    }


    @GetMapping("/newendpoint")
    public Greeting functionNameIrrelevant(
            @RequestParam(value = "name", defaultValue = "World") String name) {
        System.out.println("My New Endpoint");
        Greeting greetingMessage =
                new Greeting(counter.incrementAndGet(), String.format(template, name));
        return greetingMessage;
    }



}
