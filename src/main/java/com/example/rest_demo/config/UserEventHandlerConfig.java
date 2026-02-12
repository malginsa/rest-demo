package com.example.rest_demo.config;

import com.example.rest_demo.repo.UserQueryRepository;
import com.example.rest_demo.jmsemulation.PrintUserEventListener;
import com.example.rest_demo.jmsemulation.UserQueryEventListenerImpl;
import com.example.rest_demo.jmsemulation.UserEventHandler;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.List;

@Configuration
public class UserEventHandlerConfig {

    @Autowired
    private UserQueryRepository userQueryRepository;

    @Bean
    public UserEventHandler userEventHandler() {
        return new UserEventHandler(List.of(
                new PrintUserEventListener(),
                new UserQueryEventListenerImpl(userQueryRepository)
        ));
    }
}
