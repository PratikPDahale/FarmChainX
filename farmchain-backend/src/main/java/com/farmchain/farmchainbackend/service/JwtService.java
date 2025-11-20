package com.farmchain.farmchainbackend.service;

import java.util.Date;
import java.time.Instant;
import java.time.temporal.ChronoUnit;

import org.springframework.stereotype.Service;

import com.farmchain.farmchainbackend.entity.User;

import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;

@Service
public class JwtService {

    private final String SECRET = "Yh67HYTqplLs9FzxPqT5WkG8R0Np3Kx8UoPw9Vb3FdLqD7FvS6HxNc1Zt8QkLp2R";

    public String generateToken(User user) {
        return Jwts.builder()
                .claim("role", user.getRole().name())
                .claim("email", user.getEmail())
                .setSubject(user.getId().toString())
                .setIssuedAt(new Date())
                .setExpiration(Date.from(Instant.now().plus(2, ChronoUnit.HOURS)))
                .signWith(SignatureAlgorithm.HS256, SECRET)
                .compact();
    }

    public String extractEmail(String token) {
        return Jwts.parser().setSigningKey(SECRET)
                .parseClaimsJws(token).getBody().get("email").toString();
    }
}

