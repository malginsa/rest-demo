package com.example.rest_demo.service;

import com.example.rest_demo.entity.User;

public interface UserCommandService {

    User create(User user);

    void delete(long id);

    User update(User user);
}
