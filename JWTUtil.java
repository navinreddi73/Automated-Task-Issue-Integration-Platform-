package com.dev.project.dev.project;

import lombok.Getter;
import org.springframework.stereotype.Component;
import javax.crypto.SecretKey;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import java.util.Date;

@Getter
@Component
public class JWTUtil {

    private final SecretKey key;
    private final long expiration = 1000L * 60 * 60 * 24; // 24 hours (1 day)

    public JWTUtil() {
        String secret = System.getenv("JWT_SECRET");

        // If env variable missing → use fallback key
        if (secret == null || secret.length() < 32) {
            // JWT secret must be minimum 32 characters
            secret = "ThisIsADevelopmentSecretKey1234567890";
        }

        key = Keys.hmacShaKeyFor(secret.getBytes());
    }


    public String generateToken(String subject) {
        Date expireTime = new Date(System.currentTimeMillis() + expiration);
        return Jwts.builder()


                .setSubject(subject)
                .setIssuedAt(new Date())
                .setExpiration(expireTime)
                .signWith(key)
                .compact();
    }

}
}
