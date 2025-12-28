package com.example.auth.repos;

import java.util.Optional;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.auth.model.User;

public interface UserRepo extends JpaRepository<User,UUID> {
     Optional<User> findByEmail(String email);

}
