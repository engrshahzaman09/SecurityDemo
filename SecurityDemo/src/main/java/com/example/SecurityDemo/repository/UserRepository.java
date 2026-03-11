package com.example.SecurityDemo.repository;

import com.example.SecurityDemo.model.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface  UserRepository extends JpaRepository<User,Long> {
    User findByUsername(String username);
}
