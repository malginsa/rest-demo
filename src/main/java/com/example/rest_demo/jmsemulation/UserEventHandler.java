package com.example.rest_demo.jmsemulation;

import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserEventHandler {

    private final List<UserEventListener> listeners;

    public UserEventHandler(List<UserEventListener> listeners) {
        this.listeners = listeners;
    }

    public void handle(UserEvent event) {
        listeners.forEach(listener -> listener.onUserEvent(event));
    }
}
