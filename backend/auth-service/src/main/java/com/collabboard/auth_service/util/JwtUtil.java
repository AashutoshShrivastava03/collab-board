package com.collabboard.auth_service.util;

import com.auth0.jwt.JWT;
import com.auth0.jwt.algorithms.Algorithm;
import org.springframework.stereotype.Component;

import com.auth0.jwt.JWT;
import com.auth0.jwt.algorithms.Algorithm;
import com.auth0.jwt.interfaces.DecodedJWT;
import org.springframework.stereotype.Component;

import java.util.Date;

@Component
public class JwtUtil {

    private static final String SECRET_KEY = "collabboard_secret_key";
    private final Algorithm algorithm = Algorithm.HMAC256(SECRET_KEY);


    public String generateToken(Long userId, String email) {
        return JWT.create()
                .withSubject(String.valueOf(userId))   // 👈 userId
                .withClaim("email", email)
                .sign(algorithm);
    }

    public String validateAndGetSubject(String token) {
        DecodedJWT jwt = JWT.require(algorithm)
                .build()
                .verify(token);

        return jwt.getSubject();
    }
}