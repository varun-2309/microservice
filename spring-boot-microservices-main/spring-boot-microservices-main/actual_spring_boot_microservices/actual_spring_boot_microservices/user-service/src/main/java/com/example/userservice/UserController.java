package com.example.userservice;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

@RestController
@RequestMapping("/users")
public class UserController {

    @GetMapping("/{id}")
    public User getUser(@PathVariable int id) {
        if (id == 1) {
            return new User(1, "Rahul", "rahul@example.com");
        }
        if (id == 2) {
            return new User(2, "Anita", "anita@example.com");
        }
        throw new ResponseStatusException(HttpStatus.NOT_FOUND, "User not found: " + id);
    }
}
