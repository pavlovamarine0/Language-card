package com.maryna.LanguageCard.Services;

import com.nimbusds.jwt.JWTClaimsSet;
import org.springframework.stereotype.Service;

import java.sql.Date;
import java.time.Duration;
import java.time.Instant;

@Service
public class JWTService {
    public String create(int userId){
        var now = Instant.now();
        var expiresAt = now.plus(Duration.ofDays(7));
        var claims = new JWTClaimsSet.Builder()
                .subject(String.valueOf(userId))
                .issueTime(Date.from(now))
                .expirationTime(Date.from(expiresAt))
                .build();
    }
}
