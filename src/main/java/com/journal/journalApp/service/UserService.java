package com.journal.journalApp.service;

import com.journal.journalApp.entity.JournalEntry;
import com.journal.journalApp.entity.User;
import com.journal.journalApp.repository.UserRepository;
import org.bson.types.ObjectId;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;


@Component
public class UserService {

    @Autowired
    private UserRepository userRepository;

    private static final PasswordEncoder passwordEncoder = new BCryptPasswordEncoder();

    // Use for NEW user creation — encodes plain text password
    public void saveEntry(User user) {
        user.setPassword(passwordEncoder.encode(user.getPassword()));
        user.setRoles(Arrays.asList("USER"));
        userRepository.save(user);
    }

    // Use for UPDATING existing user — encodes new plain text password only
    public void updateUser(User userInDb, String newUsername, String newPassword) {
        userInDb.setUsername(newUsername);
        userInDb.setPassword(passwordEncoder.encode(newPassword)); // encode fresh plain text
        userRepository.save(userInDb);
    }

    // Use when saving user without changing password (e.g., updating journal list)
    public void saveUserDirectly(User user) {
        userRepository.save(user);
    }

    public List<User> getAll(){
        return userRepository.findAll();
    }

    public Optional<User> getUserById(ObjectId userId){
        return userRepository.findById(userId);
    }

    public void deleteUserById(ObjectId userId){
        userRepository.deleteById(userId);
    }

    public User findByUsername(String username) {
        return userRepository.findByusername(username);
    }
}
