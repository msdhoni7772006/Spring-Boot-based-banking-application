package com.banking.service;

import com.banking.entity.Admin;
import com.banking.repository.AdminRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class AuthService {
    
    @Autowired
    private AdminRepository adminRepository;
    
    public Optional<Admin> authenticate(String username, String password) {
        return adminRepository.findByUsernameAndPassword(username, password);
    }
    
    public Admin createAdmin(String username, String password, Admin.Role role) {
        Admin admin = new Admin(username, password, role);
        return adminRepository.save(admin);
    }
    
    public boolean isUsernameExists(String username) {
        return adminRepository.existsByUsername(username);
    }
}