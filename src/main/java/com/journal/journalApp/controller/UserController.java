package com.journal.journalApp.controller;

import com.journal.journalApp.entity.User;
import com.journal.journalApp.repository.UserRepository;
import com.journal.journalApp.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/user")
public class UserController {

    @Autowired
    private UserService userService;

    @GetMapping
    public List<User> getAllUser() {
        return userService.getAll();
    }

    @PostMapping
    public void createUser(@RequestBody User myUser) {
        userService.saveEntry(myUser);
    }

    @PutMapping("/{username}")
    public ResponseEntity<?> updateUser(@RequestBody User myUser,@PathVariable String username) {
        User userInDb = userService.findByUsername(username);
        if (userInDb != null) {
            userInDb.setUsername(myUser.getUsername());
            userInDb.setPassword(myUser.getPassword());
            userService.saveEntry(userInDb);
        }
        return new ResponseEntity<>(userInDb, HttpStatus.OK);
    }

}
