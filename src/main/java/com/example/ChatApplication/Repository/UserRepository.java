package com.example.ChatApplication.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.ChatApplication.Model.Users;

public interface UserRepository extends JpaRepository<Users,Long> {

     Users findByUsername(String username);
}
