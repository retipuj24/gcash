package com.jupiter.gcash.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.jupiter.gcash.model.User;
import com.jupiter.gcash.repository.UserRepository;


@RestController
@RequestMapping("/api")
public class UserController {
    @Autowired
    private UserRepository userRepository;

    @PostMapping("/createUser")
    public ResponseEntity<User> createUser(@RequestBody User user) {
        // The save() method inserts the data into the database
        User savedUser = userRepository.save(user);
        return new ResponseEntity<>(savedUser, HttpStatus.CREATED);
    }

    @GetMapping("/users")
    public Iterable<User> getAllUsers() {
        return userRepository.findAll();       
    }

    @DeleteMapping("/users/{id}")
    public ResponseEntity<String> deleteUser(@PathVariable Long id) {
        userRepository.deleteById(id);
        return ResponseEntity.ok("User deleted successfully!");
    }

    @GetMapping("/users/{id}")
    public Optional<User> getUserById(@PathVariable Long id) {
        return userRepository.findById(id);    
    }

    @GetMapping("/users/phoneNumber/{phoneNumber}")
    public Optional<User> getUserByPhoneNumber(@PathVariable String phoneNumber) {
        return userRepository.findByPhoneNumber(phoneNumber);
    }    
    
    @GetMapping("/users/email/{email}")
    public Optional<User> getUserByEmail(@PathVariable String email) {
        return userRepository.findByEmail(email);
    }

    @PutMapping("/users/{id}")
    public void updateUser(@PathVariable Long id, @RequestBody User user) {
        userRepository.findById(id).ifPresent(u -> {
        u.setPin(user.getPin());
        userRepository.save(u); // Performs the UPDATE query
        });
    }

    // added code for getting user with pin required
    // @PostMapping("/users/phoneNumber/{phoneNumber}/{pin}")
    @PostMapping("/users/phoneNumber")
    public Optional<User> getUserByPhoneNumber(
                @RequestBody String phoneNumber,
                @RequestBody String pin) {
            return userRepository.findByPhoneNumber(phoneNumber)
            .filter(u -> u.getPin().equals(pin));
    }

    @PostMapping("/users/email")
    public Optional<User> getUserByEmail(
                @RequestBody String email,
                @RequestBody String pin) {
            return userRepository.findByEmail(email)
            .filter(u -> u.getPin().equals(pin));
    }

}
