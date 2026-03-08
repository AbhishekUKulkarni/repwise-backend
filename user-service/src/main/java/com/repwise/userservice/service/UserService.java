package com.repwise.userservice.service;

import com.repwise.userservice.dto.UserRequest;
import com.repwise.userservice.dto.UserResponse;

import java.util.List;

public interface UserService {
    UserResponse createUser(UserRequest request);

    UserResponse getUserById(Long id);

    List<UserResponse> searchByNamePrefix(String prefix);

    List<UserResponse> getAllUsers();

    UserResponse updateUser(Long id, UserRequest request);

    void deleteUser(Long id);

    String loginUser(UserRequest request);
}