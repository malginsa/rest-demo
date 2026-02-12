package com.example.rest_demo.jmsemulation;

import static java.lang.IO.println;

public class PrintUserEventListener implements UserEventListener{
    @Override
    public void onUserEvent(UserEvent event) {
        println("User " + event.type() + ": " + event.user());
    }
}
