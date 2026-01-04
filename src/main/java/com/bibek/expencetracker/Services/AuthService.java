package com.bibek.expencetracker.Services;

import com.bibek.expencetracker.Dto.LoginRequest;
import com.bibek.expencetracker.Dto.LoginResponse;
import com.bibek.expencetracker.Dto.SignUpRequest;
import com.bibek.expencetracker.Entity.User;
import com.bibek.expencetracker.Repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Optional;
import java.util.Set;

@Service
@RequiredArgsConstructor  //for authmanager why?
public class AuthService {

    private static final PasswordEncoder passwordEncoder = new BCryptPasswordEncoder();
    @Autowired
    private final AuthenticationManager authenticationManager;
    private final AuthUtil authUtil;
    @Autowired
    private UserRepository userRepository;

    public void registerUser(SignUpRequest dto) {

        try {
            if (userRepository.existsByEmail(dto.getEmail())) {
                throw new RuntimeException("Email already registered");
            }
            if (userRepository.existsByuserName(dto.getUserName())) {
                throw new RuntimeException("Username Already Taken");
            }
            String encoded = passwordEncoder.encode(dto.getPassWord());
            User user = User.builder()
                    .userName(dto.getUserName())
                    .passWord(encoded)
                    .email(dto.getEmail())
                    .roles(Arrays.asList("USER"))
                    .createdAt(LocalDateTime.now())
                    .build();
            userRepository.save(user);
        } catch (Exception e) {
            throw new RuntimeException("Failed to register user: " + e.getMessage());
        }
    }

    public LoginResponse authenticateUser(LoginRequest dto) {


        Authentication authentication = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(dto.getEmail(), dto.getPassWord())
        );

        UserDetails userDetails = (UserDetails) authentication.getPrincipal();

        User user = userRepository.findByEmail(userDetails.getUsername()).orElseThrow();
        String token = authUtil.generateAccessToken(user);
        return new LoginResponse(token, user.getEmail());


    }
}
//JWT allows stateless authentication. After login, the server does
// not store session data. Each request carries a signed token
// which the backend verifies to identify the user securely