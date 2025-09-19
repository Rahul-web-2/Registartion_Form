package com.registrationForm.Registartion_Form.service;

import com.registrationForm.Registartion_Form.model.User;
import com.registrationForm.Registartion_Form.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

@Service
public class UserService {

    @Autowired
    private UserRepository userRepository;

    @Autowired BCryptPasswordEncoder passwordEncoder;


    public User registration(User user) {

        if (user.getFirstname() == null || user.getFirstname().isEmpty()) {
            throw new IllegalArgumentException("First name is required");
        }

        if(user.getLastname() ==  null || user.getLastname().isEmpty()){
            throw new IllegalArgumentException("Last name is required");
        }

        if(user.getEmail() == null || user.getEmail().isEmpty()){
            throw new IllegalArgumentException("Email is required");
        }

        if (user.getPassword() == null || user.getPassword().isEmpty()){
            throw new IllegalArgumentException("Password is required");
        }

        if (user.getConfirmPassword() == null || user.getConfirmPassword().isEmpty()){
            throw new IllegalArgumentException("Confirm password is required");
        }

        if(!user.getConfirmPassword().equals(user.getPassword()) ){
            throw new IllegalArgumentException("Passwords do not match");
        }

        if (userRepository.existsByEmail(user.getEmail())) {
            throw new RuntimeException("Email is already registered");
        }

        String encodedPassword = passwordEncoder.encode(user.getPassword());
        user.setPassword(encodedPassword);

        user.setConfirmPassword(null);

        return userRepository.save(user) ;
    }

    public User login(String email, String rawPassword){
        User user = userRepository.findByEmail(email);

        if (user != null && passwordEncoder.matches(rawPassword, user.getPassword())){
            return user;
        }
        throw new RuntimeException("Invalid email or password");
    }
}
