package com.collabboard.api_gateway.util;

import com.auth0.jwt.JWT;
import com.auth0.jwt.algorithms.Algorithm;
import com.auth0.jwt.interfaces.DecodedJWT;
import org.springframework.stereotype.Component;

@Component
public class JwtUtil {

    private static final String SECRET_KEY = "collabboard_secret_key";
    private final Algorithm algorithm = Algorithm.HMAC256(SECRET_KEY);

    public DecodedJWT validate(String token) {
        return JWT.require(algorithm)
                .build()
                .verify(token);
    }

    public Long extractUserId(String token) {
        DecodedJWT jwt = JWT.require(algorithm).build().verify(token);
        return Long.valueOf(jwt.getSubject());
    }
}