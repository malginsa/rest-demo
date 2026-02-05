package com.example.rest_demo.service;

import com.example.rest_demo.entity.User;

public interface UserService {

    User findById(long id);

    User createUser(User user);

    void deleteById(long id);
}
