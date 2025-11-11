package com.example.ChatApplication.Services;

import com.example.ChatApplication.Model.Users;

public interface UserService {
void registerUser(Users user) throws Exception;
    boolean validateUser(String username, String password) throws Exception;
     Users getUserByUsername(String username);
} 
