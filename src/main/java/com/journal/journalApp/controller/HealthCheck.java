package com.journal.journalApp.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

//special type of component or class which handel http request
//all return automatically convert to json
@RestController
public class HealthCheck {
    //map this function with get method
    @GetMapping("/health-check")
    public String healthCheck() {
        return "OK";
    }
}
