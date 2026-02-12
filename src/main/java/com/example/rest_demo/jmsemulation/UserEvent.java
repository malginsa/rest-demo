package com.example.rest_demo.jmsemulation;

import com.example.rest_demo.entity.UserCommand;

public record UserEvent(
        UserEventType type,
        UserCommand user) {}
