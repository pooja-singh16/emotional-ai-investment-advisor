package com.pooja.backend.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.pooja.backend.model.User;

public interface UserRepository extends JpaRepository<User, Long> {
}