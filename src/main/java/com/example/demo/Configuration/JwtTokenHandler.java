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
        for (Role role : employee.getRoles()) {
           role.setEmployee(null);
        }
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
        try {
            Claims claims = jwtParser.parseClaimsJws(token).getBody();

            Date now = new Date();
            return claims.getExpiration().after(now);

        } catch (Exception e) {
            return false;
        }
    }

    public String getSubject(String token) {
        return jwtParser.parseClaimsJws(token).getBody().getSubject();
    }
}






