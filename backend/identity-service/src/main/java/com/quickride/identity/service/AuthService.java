package com.quickride.identity.service;

import com.quickride.identity.dto.AuthRequest;
import com.quickride.identity.entity.User;
import com.quickride.identity.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class AuthService {

    @Autowired
    private UserRepository repository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    private JwtService jwtService;

    public String saveUser(AuthRequest credential) {
        User user = new User();
        user.setName(credential.getName());
        user.setEmail(credential.getEmail());
        user.setRole(credential.getRole());
        user.setPassword(passwordEncoder.encode(credential.getPassword()));
        repository.save(user);
        return "User added to the system";
    }

    public String generateToken(String username) {
        return jwtService.generateToken(username);
    }

    public void validateToken(String token) {
        jwtService.validateToken(token);
    }
}