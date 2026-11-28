package com.maryna.LanguageCard.Services;

import com.maryna.LanguageCard.Exceptions.UnauthorizedException;
import com.nimbusds.jose.JOSEException;
import com.nimbusds.jose.JWSAlgorithm;
import com.nimbusds.jose.JWSHeader;
import com.nimbusds.jose.KeyLengthException;
import com.nimbusds.jose.crypto.MACSigner;
import com.nimbusds.jose.crypto.MACVerifier;
import com.nimbusds.jwt.JWTClaimsSet;
import com.nimbusds.jwt.SignedJWT;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.nio.charset.StandardCharsets;
import java.sql.Date;
import java.text.ParseException;
import java.time.Duration;
import java.time.Instant;

@Service
public class JWTService {
    private final String _secret;
    private final Duration _lifeTime;
    public JWTService(@Value("${jwt.secret}")String secret, @Value("${jwt.lifetime}")Duration lifeTime){
        _secret = secret;
        _lifeTime = lifeTime;
    }
    public String create(int userId){
        var now = Instant.now();
        var expiresAt = now.plus(_lifeTime);
        var claims = new JWTClaimsSet.Builder()
                .subject(String.valueOf(userId))
                .issueTime(Date.from(now))
                .expirationTime(Date.from(expiresAt))
                .build();
        var jwt = new SignedJWT(new JWSHeader(JWSAlgorithm.HS256), claims);
        try {
            jwt.sign(new MACSigner(_secret.getBytes(StandardCharsets.UTF_8)));
        }
        catch(JOSEException e){
            throw new IllegalStateException(e);
        }
        return jwt.serialize();
    }
    public int verify(String token){
        try{
            var jwt = SignedJWT.parse(token);
            if(!JWSAlgorithm.HS256.equals(jwt.getHeader().getAlgorithm()) || !jwt.verify(new MACVerifier(_secret.getBytes(StandardCharsets.UTF_8)))){
                throw new UnauthorizedException("The token is not valid!");
            }
            var claims = jwt.getJWTClaimsSet();
            var expireAt = claims.getExpirationTime();
            if(expireAt == null || !expireAt.toInstant().isAfter(Instant.now())){
                throw new UnauthorizedException("The token is not valid!");
            }
            return Integer.parseInt(claims.getSubject());
        }
        catch(ParseException | JOSEException j){
            throw new UnauthorizedException("The token is not valid!");
        }

    }
}
