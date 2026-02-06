package com.example.rest_demo.controller;

import com.example.rest_demo.entity.UserQuery;
import com.example.rest_demo.service.UserQueryService;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/users")
@Validated
public class UserQueryController {

    private final UserQueryService userQueryService;

    public UserQueryController(UserQueryService userQueryService) {
        this.userQueryService = userQueryService;
    }

    @GetMapping("/{id}")
    public ResponseEntity<UserQuery> findByIdV1(@PathVariable long id) {
        return ResponseEntity.ok(userQueryService.findById(id));
    }

    @GetMapping("/all")
    public ResponseEntity<Page<UserQuery>> findAllV1(
            @RequestParam(defaultValue = "0") @Min(0) int page,
            @RequestParam(defaultValue = "10") @Min(1) @Max(100) int size )
    {
        Pageable pageable = PageRequest.of(page, size);
        Page<UserQuery> userPage = userQueryService.findAll(pageable);
        return ResponseEntity.ok(userPage);
    }
}
