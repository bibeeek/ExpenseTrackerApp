package com.bibek.expencetracker.Dto;

import com.bibek.expencetracker.Entity.User;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;
import org.springframework.beans.factory.annotation.Autowired;


//dto=data transfer object, simple data holder seperate from the user entity,
//accept input from the api
//yeta bata auxa api ma
@Data
@Getter
@Setter
public class SignUpRequest {

    private String userName;
    private String email;
    private String passWord;



    }

