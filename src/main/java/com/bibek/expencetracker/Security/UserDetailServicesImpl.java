package com.bibek.expencetracker.Security;

import com.bibek.expencetracker.Repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Component;

import java.util.Optional;

@Component
public class UserDetailServicesImpl implements UserDetailsService {


    @Autowired
    private UserRepository repository;

    @Override
    public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException {
        com.bibek.expencetracker.Entity.User userOptional = repository.findByEmail(email).orElseThrow(()->new UsernameNotFoundException("user not found with email"));

           return org.springframework.security.core.userdetails.User.builder().
                username(userOptional.getEmail())
                .password(userOptional.getPassWord())
                .roles(userOptional.getRoles().toArray(new String[0]))
                .build();


    }
}
