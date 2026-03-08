package com.repwise.userservice.service.impl;

import java.util.Collection;
import java.util.Collections;


import com.repwise.userservice.entity.User;


import org.springframework.lang.Nullable;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;

import org.springframework.security.core.userdetails.UserDetails;

@SuppressWarnings("serial")
public class CustomUserDetails implements UserDetails {



    private final User user;
    public CustomUserDetails(User user) {
        super();
        this.user = user;
    }

    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {

        String role = "ROLE_" + user.getRole();

        System.out.println("SECURITY LOG → Authority assigned: " + role);

        return Collections.singleton(
                new SimpleGrantedAuthority(role)
        );
    }

    @Override
    public @Nullable String getPassword() {

        return user.getPassword();
    }

    @Override
    public String getUsername() {

        return user.getUsername();
    }

    @Override
    public boolean isAccountNonExpired() {
        return true;
    }

    @Override
    public boolean isAccountNonLocked() {
        return true;
    }

    @Override
    public boolean isCredentialsNonExpired() {
        return true;
    }

    @Override
    public boolean isEnabled() {
        return true;
    }



}