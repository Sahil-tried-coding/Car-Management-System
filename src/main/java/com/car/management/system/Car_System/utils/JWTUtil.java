package com.car.management.system.Car_System.utils;

import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import org.springframework.stereotype.Component;

import javax.crypto.SecretKey;
import java.util.Date;


@Component
public class JWTUtil {


    private final long expiry  = 1000*60*60;

    private final String secret= "this_is_my_secret_key_which_is_enough_1234597";

    private final SecretKey Keys = io.jsonwebtoken.security.Keys.hmacShaKeyFor(secret.getBytes());



    public String generate(String username){

        return Jwts.builder()
                .setSubject(username)
                .setIssuedAt(new Date())
                .setExpiration(new Date(System.currentTimeMillis() + expiry) )
                .signWith(Keys)
                .compact();

    }



}
