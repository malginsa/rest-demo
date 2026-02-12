package com.example.rest_demo.service;

import com.example.rest_demo.entity.UserCommand;

public interface UserCommandService {

    UserCommand create(UserCommand user);

    void delete(long id);

    UserCommand update(UserCommand user);
}
