package com.example.rest_demo.controller;

import com.example.rest_demo.entity.UserCommand;
import com.example.rest_demo.service.UserCommandService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import static org.springframework.http.HttpStatus.NO_CONTENT;

@RestController
@RequestMapping("/api/v1/users")
public class UserCommandController {

    private final UserCommandService userCommandService;

    public UserCommandController(UserCommandService userCommandService) {
        this.userCommandService = userCommandService;
    }

    @PostMapping
    public ResponseEntity<UserCommand> createUserV1(@Valid @RequestBody UserCommand user) {
        return ResponseEntity.ok(userCommandService.create(user));
    }

    @PutMapping
    public ResponseEntity<UserCommand> updateUserV1(@Valid @RequestBody UserCommand user) {
        return ResponseEntity.ok(userCommandService.update(user));
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(NO_CONTENT)
    public void deleteUserV1(@PathVariable long id) {
        userCommandService.delete(id);
    }
}
