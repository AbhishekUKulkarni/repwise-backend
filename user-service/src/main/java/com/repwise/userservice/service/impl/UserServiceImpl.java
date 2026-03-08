package com.repwise.userservice.service.impl;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import com.repwise.userservice.dto.UserRequest;
import com.repwise.userservice.dto.UserResponse;
import com.repwise.userservice.entity.User;
import com.repwise.userservice.exception.*;
import com.repwise.userservice.repository.UserRepository;
import com.repwise.userservice.service.UserService;

@Service
public class UserServiceImpl implements UserService {

    @Autowired
    private final UserRepository repository;
    private final PasswordEncoder passwordEncoder;
    private final AuthenticationManager authenticationManager;
    private final JwtService jwtService;

    public UserServiceImpl(UserRepository repository, PasswordEncoder passwordEncoder,AuthenticationManager authenticationManager,JwtService jwtService) {
        super();
        this.repository = repository;
        this.passwordEncoder = passwordEncoder;
        this.authenticationManager = authenticationManager;
        this.jwtService = jwtService;
    }




    private UserResponse mapToResponse(User user) {

        return new UserResponse(
                user.getId(),
                user.getName(),
                user.getEmail(),
                user.getUsername()
        );
    }


    @Override
    public UserResponse createUser(UserRequest request) {
        if (repository.findByEmail(request.email()).isPresent()) {
            throw new EmailAlreadyExistsException("Email already registered");
        }
        User user = new User();
        user.setName(request.name());
        user.setEmail(request.email());
        user.setUsername(request.email().substring(0, request.email().indexOf("@")));
        user.setPassword(passwordEncoder.encode(request.password()));

        return mapToResponse(repository.save(user));
    }




    @Override
    public UserResponse getUserById(Long id) {

        User user = repository.findById(id)
                .orElseThrow(() -> new UserNotFoundException("User not found"));

        return mapToResponse(user);
    }

    @Override
    public List<UserResponse> getAllUsers() {

        return repository.findAll()
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    @Override
    public UserResponse updateUser(Long id, UserRequest request) {

        User user = repository.findById(id)
                .orElseThrow(() -> new UserNotFoundException("User not found"));

        user.setName(request.name());
        user.setEmail(request.email());
        user.setUsername(request.email().substring(0, request.email().indexOf("@")));
        user.setPassword(passwordEncoder.encode(request.password()));

        return mapToResponse(repository.save(user));
    }

    @Override
    public void deleteUser(Long id) {
        if (!repository.existsById(id))
            throw new UserNotFoundException("User not found");

        repository.deleteById(id);
    }

    @Override
    public List<UserResponse> searchByNamePrefix(String prefix) {

        return repository.findByNameStartingWithIgnoreCase(prefix)
                .stream()
                .map(this::mapToResponse)
                .toList();
    }


    @Override
    public String loginUser(UserRequest request) {

        String username =
                request.email().substring(0, request.email().indexOf("@"));

        try {

            Authentication auth =
                    authenticationManager.authenticate(
                            new UsernamePasswordAuthenticationToken(
                                    username,
                                    request.password()
                            )
                    );

            System.out.println("AUTH SUCCESS = " + auth.isAuthenticated());
            SecurityContextHolder.getContext().setAuthentication(auth);

            if(auth.isAuthenticated()) {
                return jwtService.generateToken(username);
            }

            return "LOGIN SUCCESS";

        } catch (Exception e) {

            e.printStackTrace();   // ← IMPORTANT
            return "LOGIN FAILED : " + e.getMessage();
        }
    }
}
