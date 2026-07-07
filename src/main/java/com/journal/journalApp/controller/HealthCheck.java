package com.journal.journalApp.controller;

import com.journal.journalApp.entity.User;
import com.journal.journalApp.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

//special type of component or class which handel http request
//all return automatically convert to json
@RestController
@RequestMapping("/public")
public class HealthCheck {
    //map this function with get method
    @Autowired
    private UserService userService;

    @GetMapping("/health-check")
    public String healthCheck() {
        return "OK";
    }

    @PostMapping("/create-user")
    public void createUser(@RequestBody User myUser) {
        userService.saveEntry(myUser);
    }


}


