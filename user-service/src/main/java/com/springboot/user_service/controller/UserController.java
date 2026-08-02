package com.springboot.user_service.controller;

import com.springboot.user_service.entity.User;
import com.springboot.user_service.service.UserService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/users")
@RequiredArgsConstructor
public class UserController {

    private final UserService service;

    // Get all users
    @GetMapping
    public List<User> getAllUsers() {
        return service.getAllUsers();
    }

    // Get user by ID
    @GetMapping("/{id}")
    public User getUserById(@PathVariable Long id) {
        return service.getUserById(id);
    }

    // Create a single user
    @PostMapping
    public User createUser(@Valid @RequestBody User user) {
        return service.createUser(user);
    }

    // Create multiple users
    @PostMapping("/bulk")
    public List<User> createUsers(@RequestBody List<User> users) {
        return service.createUsers(users);
    }

    // Update user
    @PutMapping("/{id}")
    public User updateUser(@PathVariable Long id,
                           @Valid @RequestBody User user) {
        return service.updateUser(id, user);
    }

    // Delete user by ID
    @DeleteMapping("/{id}")
    public String deleteUser(@PathVariable Long id) {
        service.deleteUser(id);
        return "User deleted successfully.";
    }

    // Delete multiple users by IDs
    @DeleteMapping("/bulk")
    public String deleteUsers(@RequestBody List<Long> ids) {
        service.deleteUsers(ids);
        return "Selected users deleted successfully.";
    }

    // Delete all users
    @DeleteMapping
    public String deleteAllUsers() {
        service.deleteAllUsers();
        return "All users deleted successfully.";
    }
}