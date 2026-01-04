package com.bibek.expencetracker.Dto;


import lombok.Data;
import lombok.Getter;
import lombok.Setter;
import org.springframework.security.core.parameters.P;

@Data
@Getter
@Setter
public class LoginRequest {

    private String email;
    private String passWord;


}
