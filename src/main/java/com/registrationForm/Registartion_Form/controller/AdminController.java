package com.registrationForm.Registartion_Form.controller;

import com.registrationForm.Registartion_Form.model.Admin;
import com.registrationForm.Registartion_Form.service.AdminService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/admin")
public class AdminController {

    private final AdminService adminService;

    public AdminController(AdminService adminService) {
        this.adminService = adminService;
    }

    // Login API
    @PostMapping("/login")
    public ResponseEntity<?> loginAdmin(@RequestBody Admin admin) {
        try {
            boolean success = adminService.login(admin.getEmail(), admin.getPassword());

            if (success) {
                System.out.println("Admin logged in successfully");
                return ResponseEntity.ok("Admin login successful");
            } else {
                return ResponseEntity.status(401).body("Invalid email or password");
            }

        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }
}
