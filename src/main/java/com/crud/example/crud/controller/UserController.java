package com.crud.example.crud.controller;

import com.crud.example.crud.entity.UserEntity;
import com.crud.example.crud.failure.UserNotFoundException;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.web.bind.annotation.*;
import com.crud.example.crud.repository.UserRepository;

import java.util.List;

@RestController
@RequestMapping("/users")
public class UserController {

    private final UserRepository userRepository;

    public UserController(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    // CREATE
    @PostMapping
    public UserEntity createUser(@Valid @RequestBody UserEntity user) {
        return userRepository.save(user);
    }

    // READ all
    @GetMapping
    public List<UserEntity> getAllUsers() {
        return userRepository.findAll();
    }

    @GetMapping("/page")
    public Page<UserEntity> getUsersByPage(
            @RequestParam int page,
            @RequestParam int size,
            @RequestParam(required = false) String sortBy
    ) {
        if (sortBy != null) {
            return userRepository.findAll(PageRequest.of(page, size, Sort.by(sortBy).descending()));
        }
        return userRepository.findAll(PageRequest.of(page, size));
    }

    //search by name
    @GetMapping("/searchByName")
    public List<UserEntity> getUsersByName(@RequestParam String name) {
        return userRepository.findByNameContainingIgnoreCase(name);
    }

    //search by email
    @GetMapping("/searchByEmail")
    public List<UserEntity> getUsersByEmail(@RequestParam String email) {
        return userRepository.findByEmailContainingIgnoreCase(email);
    }

    // READ by ID
    @GetMapping("/{id}")
    public UserEntity getUserById(@PathVariable Integer id) {
        return userRepository.findById(id).orElseThrow(() -> new UserNotFoundException("User not found with id: " + id));
    }

    // UPDATE
    @PutMapping("/{id}")
    public UserEntity updateUser(@PathVariable Integer id, @Valid @RequestBody UserEntity updatedUser) {
        return userRepository.findById(id).map(user -> {
            user.setName(updatedUser.getName());
            user.setEmail(updatedUser.getEmail());
            return userRepository.save(user);
        }).orElseThrow(() -> new UserNotFoundException("User not found with id: " + id));
    }

    // DELETE
    @DeleteMapping("/{id}")
    public String deleteUser(@PathVariable Integer id) {
        userRepository.deleteById(id);
        return "User deleted with id: " + id;
    }
}
