package com.repwise.userservice.controller;

import java.util.*;

import com.repwise.userservice.dto.UserRequest;
import com.repwise.userservice.dto.UserResponse;
import com.repwise.userservice.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/user")
public class UserController {

    @Autowired
    private UserService service;



    @PostMapping("/auth/register")
    public ResponseEntity<UserResponse> create(
            @RequestBody UserRequest request) {

        return ResponseEntity.ok(service.createUser(request));
    }


    @PostMapping("/login")
    public ResponseEntity<String> login(@RequestBody UserRequest request){

        return ResponseEntity.ok(service.loginUser(request));
    }



    @GetMapping("/{id}")
    public ResponseEntity<UserResponse> getById(@PathVariable Long id) {

        return ResponseEntity.ok(service.getUserById(id));
    }




    @GetMapping("/all")
    public ResponseEntity<List<UserResponse>> getAll() {

        return ResponseEntity.ok(service.getAllUsers());
    }



    @GetMapping("/search")
    public ResponseEntity<List<UserResponse>> searchUsers(
            @RequestParam String name) {

        return ResponseEntity.ok(
                service.searchByNamePrefix(name)
        );
    }



    @PutMapping("/{id}")
    public ResponseEntity<UserResponse> update(
            @Valid @PathVariable Long id,
            @RequestBody UserRequest request) {

        return ResponseEntity.ok(service.updateUser(id, request));
    }



    @DeleteMapping("/{id}")
    public ResponseEntity<String> delete(@PathVariable Long id) {
        service.deleteUser(id);

        return ResponseEntity.ok("User has been Deleted");
    }
}