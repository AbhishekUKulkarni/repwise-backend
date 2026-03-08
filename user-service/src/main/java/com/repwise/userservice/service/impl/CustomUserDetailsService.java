package com.repwise.userservice.service.impl;


import com.repwise.userservice.entity.User;
import com.repwise.userservice.repository.UserRepository;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Component;


@Component
public class CustomUserDetailsService implements UserDetailsService{



    private final UserRepository userRepository;


    public CustomUserDetailsService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @Override
    public UserDetails loadUserByUsername(String username) {

        System.out.println("SECURITY LOG → Loading user: " + username);

        User user = userRepository.findByUsername(username);

        if(user == null) {
            System.out.println("SECURITY LOG → User NOT FOUND");
            throw new UsernameNotFoundException("User Not Found");
        }

        System.out.println("SECURITY LOG → Role from DB: " + user.getRole());

        return new CustomUserDetails(user);
    }

}
