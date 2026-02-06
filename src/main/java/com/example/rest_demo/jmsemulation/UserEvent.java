package com.example.rest_demo.jmsemulation;

import com.example.rest_demo.entity.User;

public record UserEvent(
        UserEventType type,
        User user) {}
