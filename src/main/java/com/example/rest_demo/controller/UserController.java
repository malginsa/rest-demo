package com.example.rest_demo.controller;

import com.example.rest_demo.entity.User;
import com.example.rest_demo.service.UserService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import static org.springframework.http.HttpStatus.NO_CONTENT;

@RestController
@RequestMapping("/api/v1/users")
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @GetMapping("/hello")
    public ResponseEntity<String> sayHelloV1() {
        return ResponseEntity.ok("Hello, User!");
    }

    @GetMapping("/{id}")
    public ResponseEntity<User> findByIdV1(@PathVariable long id) {
        return ResponseEntity.ok(userService.findById(id));
    }

    @PostMapping
    public ResponseEntity<User> createUserV1(@Valid @RequestBody User user) {
        return ResponseEntity.ok(userService.createUser(user));
    }

    @PutMapping
    public ResponseEntity<User> updateUserV1(@Valid @RequestBody User user) {
        return ResponseEntity.ok(userService.createUser(user));
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(NO_CONTENT)
    public void deleteUserByIdV1(@PathVariable long id) {
        userService.deleteById(id);
    }

    // TODO reimplement with CQRS pattern for rest api
}
