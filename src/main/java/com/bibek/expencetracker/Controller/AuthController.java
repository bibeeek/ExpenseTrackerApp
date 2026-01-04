package com.bibek.expencetracker.Controller;


import com.bibek.expencetracker.Dto.LoginRequest;
import com.bibek.expencetracker.Dto.LoginResponse;
import com.bibek.expencetracker.Dto.SignUpRequest;
import com.bibek.expencetracker.Repository.UserRepository;
import com.bibek.expencetracker.Services.AuthService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/auth")
public class AuthController {

    @Autowired
    private AuthService authService;

    @Autowired
    private UserRepository userRepository;


    @PostMapping("/signup")
    public ResponseEntity<?> Signup(@RequestBody SignUpRequest dto){

        try {

            authService.registerUser(dto);
            return ResponseEntity.ok("User Registered Successfully");
        }
        catch (RuntimeException e){


            if (e.getMessage().contains("Email")||e.getMessage().contains("Username")){
                return ResponseEntity.status(HttpStatus.CONFLICT)
                        .body(e.getMessage());
            }
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Something wen wrong "+e.getMessage());

        }






    }
    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody LoginRequest dto){


try {
    LoginResponse user = authService.authenticateUser(dto);
    return ResponseEntity.ok(user);
}
catch (Exception e){
    return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("Incorrect email/pass");
}



        //why do we return user and how to return userobj
    }



}
