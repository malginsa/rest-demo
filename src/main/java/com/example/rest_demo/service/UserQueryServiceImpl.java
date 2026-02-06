package com.example.rest_demo.service;

import com.example.rest_demo.repo.UserQueryRepository;
import com.example.rest_demo.exception.ResourceNotFoundException;
import com.example.rest_demo.entity.UserQuery;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

@Service
public class UserQueryServiceImpl implements UserQueryService {

    private final UserQueryRepository repo;

    public UserQueryServiceImpl(UserQueryRepository repo) {
        this.repo = repo;
    }

    @Override
    public UserQuery findById(long id) {
        return repo.findById(id).orElseThrow(
                () -> new ResourceNotFoundException("User with not found for id: " + id));
    }

    @Override
    public Page<UserQuery> findAll(Pageable pageable) {
        return repo.findAll(pageable);
    }
}
