package com.registrationForm.Registartion_Form.service;


import com.registrationForm.Registartion_Form.model.Admin;
import com.registrationForm.Registartion_Form.repository.AdminRepository;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class AdminService {


    private final AdminRepository adminRepository;
    private final BCryptPasswordEncoder passwordEncoder;

    public AdminService(AdminRepository adminRepository, BCryptPasswordEncoder passwordEncoder) {
        this.adminRepository = adminRepository;
        this.passwordEncoder = passwordEncoder;
    }

    public boolean login(String email, String rawPassword) {
        Optional<Admin> admin = adminRepository.findByEmail(email);
        return admin.isPresent() && passwordEncoder.matches(rawPassword, admin.get().getPassword());
    }

}
