package com.repwise.userservice.repository;

import com.repwise.userservice.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.*;

public interface UserRepository extends JpaRepository<User, Long> {

    Optional<User> findByEmail(String email);

    User findByUsername(String Username);

    List<User> findByNameStartingWithIgnoreCase(String prefix);


}
