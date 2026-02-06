package com.example.rest_demo.service;

import com.example.rest_demo.repo.UserCommandRepository;
import com.example.rest_demo.entity.User;
import com.example.rest_demo.jmsemulation.UserEvent;
import com.example.rest_demo.jmsemulation.UserEventHandler;
import com.example.rest_demo.exception.ResourceNotFoundException;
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
    public User create(User user) {
        User savedUser = repo.save(user);
        handler.handle(new UserEvent(CREATE, savedUser));
        return savedUser;
    }

    @Override
    public User update(User user) {
        User savedUser = repo.save(user);
        handler.handle(new UserEvent(UPDATE, savedUser));
        return savedUser;
    }

    @Override
    public void delete(long id) {
        User user = repo.findById(id).orElseThrow(() ->
                new ResourceNotFoundException("User with not found for id: " + id));
        handler.handle(new UserEvent(DELETE, user));
        repo.deleteById(id);
    }
}
