package com.example.rest_demo.service;

import com.example.rest_demo.entity.UserQuery;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface UserQueryService {

    UserQuery findById(long id);

    Page<UserQuery> findAll(Pageable pageable);
}
