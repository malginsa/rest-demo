package com.example.rest_demo.service;

import com.example.rest_demo.entity.User;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface UserService {

    User findById(long id);

    User createUser(User user);

    void deleteById(long id);

    Page<User> findAll(Pageable pageable);
}
