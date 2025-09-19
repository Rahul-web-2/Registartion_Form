package com.registrationForm.Registartion_Form.controller;

import com.registrationForm.Registartion_Form.model.User;
import com.registrationForm.Registartion_Form.repository.UserRepository;
import com.registrationForm.Registartion_Form.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
public class UserController {

    @Autowired
    private UserService userService;

    @Autowired
    UserRepository userRepository;

    // Register user
    @PostMapping("/register")
    public ResponseEntity<?> registerUser(@RequestBody User user) {
        try {
            User savedUser = userService.registration(user);
            System.out.println("Users register successfully");
            return ResponseEntity.ok(savedUser);
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    // Login user
    @PostMapping("/login")
    public ResponseEntity<?> loginUser(@RequestBody User user) {
        try {
            User existingUser = userService.login(user.getEmail(), user.getPassword());
            System.out.println("Users login successfully");
            return ResponseEntity.ok(existingUser);
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    @DeleteMapping("/users")
    public ResponseEntity<String> deleteAllUsers() {
        userRepository.deleteAll();  // ✅ instance method call
        System.out.println("All users deleted successfully");
        return ResponseEntity.ok("All users deleted successfully");
    }

}
