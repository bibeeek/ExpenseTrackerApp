package com.bibek.expencetracker.Dto;


import lombok.*;

@Data
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class LoginResponse {

    String jwt;
    String email;

}
