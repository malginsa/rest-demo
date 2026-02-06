package com.example.rest_demo.jmsemulation;

import com.example.rest_demo.exception.UnsupportedEventTypeException;

public interface UserEventListener {

    void onUserEvent(UserEvent event) throws UnsupportedEventTypeException;
}
