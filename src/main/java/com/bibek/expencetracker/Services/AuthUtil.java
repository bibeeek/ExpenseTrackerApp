package com.bibek.expencetracker.Services;

import com.bibek.expencetracker.Entity.User;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import javax.crypto.SecretKey;
import java.nio.charset.StandardCharsets;
import java.util.Date;

@Component
public class AuthUtil {

    //secretkey
    @Value("${jwt.secretKey}")
    private String jwtSecretKey;


    //header
    private SecretKey getSecretKey(){
        return Keys.hmacShaKeyFor(jwtSecretKey.getBytes(StandardCharsets.UTF_8));

    }
//body
    public String generateAccessToken(User user){

        return Jwts.builder()
                .setSubject(user.getEmail())
                .claim("userId",user.getObjectId().toString())
                .setIssuedAt(new Date())
                .setExpiration(new Date(System.currentTimeMillis()+1000*60*30))
                .signWith(getSecretKey())
                .compact();
    }

    public String getUserNameFromToken(String token){
       Claims claims= Jwts.parser().verifyWith(getSecretKey())
               .build()
               .parseSignedClaims(token)
               .getPayload();
    return claims.getSubject();
    }


}
