package com.example.validationexceptionassigment.repository;

import com.example.validationexceptionassigment.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User, Long> {
}