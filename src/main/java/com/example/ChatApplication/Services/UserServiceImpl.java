package com.example.ChatApplication.Services;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.ChatApplication.Model.Users;
import com.example.ChatApplication.Repository.UserRepository;

@Service
public class UserServiceImpl implements UserService {
     @Autowired
    private UserRepository repo;

    @Override
    public void registerUser(Users user) throws Exception {
        user.setPassword(encryptPassword(user.getPassword()));
        repo.save(user);
    }

    @Override
    public boolean validateUser(String username, String password) throws Exception {
        Users user = repo.findByUsername(username);
        if (user == null) return false;

        String encrypted = encryptPassword(password);
        return user.getPassword().equals(encrypted);
    }

    private String encryptPassword(String password) throws Exception {
        MessageDigest digest = MessageDigest.getInstance("SHA-256");
        byte[] hash = digest.digest(password.getBytes(StandardCharsets.UTF_8));
        StringBuilder hexString = new StringBuilder();
        for (byte b : hash)
            hexString.append(String.format("%02x", b));
        return hexString.toString();
    }
     @Override
    public Users getUserByUsername(String username) {
        return repo.findByUsername(username);
    }
}
