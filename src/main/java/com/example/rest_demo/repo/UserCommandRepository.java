package com.example.rest_demo.repo;

import com.example.rest_demo.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserCommandRepository extends JpaRepository<User, Long> {
}
