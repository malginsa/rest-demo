package com.example.rest_demo.jmsemulation;

import com.example.rest_demo.entity.UserQuery;
import com.example.rest_demo.exception.UnsupportedEventTypeException;
import com.example.rest_demo.repo.UserQueryRepository;

public class UserQueryEventListenerImpl implements UserEventListener {

    private final UserQueryRepository repo;

    public UserQueryEventListenerImpl(UserQueryRepository repo) {
        this.repo = repo;
    }

    @Override
    public void onUserEvent(UserEvent event) {
        switch (event.type()) {
            case CREATE -> repo.save(new UserQuery(event.user()));
            case UPDATE -> repo.save(new UserQuery(event.user()));
            case DELETE -> repo.deleteById(event.user().getId());
            default -> throw new UnsupportedEventTypeException("Unknown event type: " + event.type());
        }
    }
}
