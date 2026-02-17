package com.example.demo.Configuration;

import com.example.demo.model.Employee;
import com.example.demo.model.Role;
import io.jsonwebtoken.*;
import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import java.nio.charset.StandardCharsets;
import java.security.Key;
import java.time.Duration;
import java.util.Date;

@Component
public class JwtTokenHandler {

    private final JwtBuilder jwtBuilder;
    private final JwtParser jwtParser;
    private final Duration timeExpired;

    public JwtTokenHandler(
            @Value("${token.secret}") String secret,
            @Value("${token.time}") String timeExpiredStr
    ) {
        this.timeExpired = Duration.parse(timeExpiredStr); // parse ISO-8601 duration string

        Key key = Keys.hmacShaKeyFor(secret.getBytes(StandardCharsets.UTF_8));
        this.jwtBuilder = Jwts.builder().signWith(key, SignatureAlgorithm.HS256);
        this.jwtParser = Jwts.parserBuilder().setSigningKey(key).build();
    }
    public String createToken(Employee employee) {
//        for (Role role : employee.getRoles()) {
//
//        }
        Date now = new Date();
        Date expiryDate = Date.from(now.toInstant().plus(timeExpired));
        return jwtBuilder
                .setSubject(employee.getName())
                .setIssuedAt(now)
                .setExpiration(expiryDate)
                .claim("roles", employee.getRoles())
                .compact();

    }
    public boolean validateToken(String token) {
        // 1. Check for null or empty string
        if (token == null || token.trim().isEmpty()) {
            return false;
        }

        try {
            // 2. Parse the token.
            // This method validates the signature AUTOMATICALLY.
            // It will throw an exception if the signature is invalid or the token is malformed.
            Claims claims = jwtParser.parseClaimsJws(token).getBody();

            // 3. Check Expiration against CURRENT TIME (Not IssuedAt)
            // Note: Most JWT libraries (like JJWT) actually throw an ExpiredJwtException
            // automatically at step 2, rendering this manual check redundant unless
            // your parser is configured to ignore expiration.
            Date expiration = claims.getExpiration();
            if (expiration != null && expiration.before(new Date())) {
                return false;
            }

            return true;

        } catch (Exception e) {
            throw  new JwtException("Invalid token");
            // 4. Catch validation errors (ExpiredJwtException, SignatureException, MalformedJwtException)
            // You should log the error here: logger.error("Invalid JWT: {}", e.getMessage());

        }
    }

    }

