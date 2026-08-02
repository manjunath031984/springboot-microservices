package com.springboot.user_service.service;

import com.springboot.user_service.entity.User;
import com.springboot.user_service.exception.ResourceNotFoundException;
import com.springboot.user_service.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository repository;

    // Get all users
    public List<User> getAllUsers() {
        return repository.findAll();
    }

    // Get user by ID
    public User getUserById(Long id) {
        return repository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("User not found with id " + id));
    }

    // Create a single user
    public User createUser(User user) {
        return repository.save(user);
    }

    // Create multiple users
    public List<User> createUsers(List<User> users) {
        return repository.saveAll(users);
    }

    // Update user
    public User updateUser(Long id, User user) {

        User existingUser = getUserById(id);

        existingUser.setFirstName(user.getFirstName());
        existingUser.setLastName(user.getLastName());
        existingUser.setEmail(user.getEmail());
        existingUser.setPhone(user.getPhone());
        existingUser.setCity(user.getCity());
        existingUser.setState(user.getState());
        existingUser.setCountry(user.getCountry());

        return repository.save(existingUser);
    }

    // Delete user by ID
    public void deleteUser(Long id) {
        User user = getUserById(id);
        repository.delete(user);
    }

    // Delete multiple users by IDs
    public void deleteUsers(List<Long> ids) {
        repository.deleteAllById(ids);
    }

    // Truncate users table
    public void deleteAllUsers() {
        repository.truncateUsers();
    }
}