package com.example.rest_demo.service;

import com.example.rest_demo.entity.UserCommand;
import com.example.rest_demo.repo.UserCommandRepository;
import com.example.rest_demo.jmsemulation.UserEvent;
import com.example.rest_demo.jmsemulation.UserEventHandler;
import com.example.rest_demo.exception.ResourceNotFoundException;
import jakarta.validation.Valid;
import org.springframework.stereotype.Service;

import static com.example.rest_demo.jmsemulation.UserEventType.*;

@Service
public class UserCommandServiceImpl implements UserCommandService {

    private final UserCommandRepository repo;
    private final UserEventHandler handler;

    public UserCommandServiceImpl(UserCommandRepository repo,
                                  UserEventHandler handler) {
        this.repo = repo;
        this.handler = handler;
    }

    @Override
    public UserCommand create(@Valid UserCommand user) {
        UserCommand savedUser = repo.save(user);
        handler.handle(new UserEvent(CREATE, savedUser));
        return savedUser;
    }

    @Override
    public UserCommand update(@Valid UserCommand user) {
        UserCommand savedUser = repo.save(user);
        handler.handle(new UserEvent(UPDATE, savedUser));
        return savedUser;
    }

    @Override
    public void delete(long id) {
        UserCommand user = repo.findById(id).orElseThrow(() ->
                new ResourceNotFoundException("User with not found for id: " + id));
        handler.handle(new UserEvent(DELETE, user));
        repo.deleteById(id);
    }
}
