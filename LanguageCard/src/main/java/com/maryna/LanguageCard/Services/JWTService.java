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
import org.springframework.security.oauth2.jose.jws.MacAlgorithm;
import org.springframework.security.oauth2.jwt.JwsHeader;
import org.springframework.security.oauth2.jwt.JwtClaimsSet;
import org.springframework.security.oauth2.jwt.JwtEncoder;
import org.springframework.security.oauth2.jwt.JwtEncoderParameters;
import org.springframework.stereotype.Service;

import javax.crypto.SecretKey;
import java.nio.charset.StandardCharsets;
import java.sql.Date;
import java.text.ParseException;
import java.time.Duration;
import java.time.Instant;

@Service
public class JWTService {
    private final JwtEncoder _jwtEncoder;
    private final Duration _lifeTime;
    private final SecretKey _secret;
    public JWTService(@Value("${jwt.lifetime}")Duration lifeTime, JwtEncoder jwtEncoder, @Value("${jwt.secret}")SecretKey secretKey){
        _jwtEncoder = jwtEncoder;
        _lifeTime = lifeTime;
        _secret = secretKey;
    }
    public String create(int userId){
        var now = Instant.now();
        var expiresAt = now.plus(_lifeTime);
        var claims = JwtClaimsSet.builder()
                .subject(String.valueOf(userId))
                .issuedAt(now)
                .expiresAt(expiresAt)
                .build();
        var header = JwsHeader.with(MacAlgorithm.HS256).build();
        var token = _jwtEncoder.encode(JwtEncoderParameters.from(header, claims)).getTokenValue();
        return token;
    }

   public int verify(String token){
        try{
            var jwt = SignedJWT.parse(token);
            if(!JWSAlgorithm.HS256.equals(jwt.getHeader().getAlgorithm()) || !jwt.verify(new MACVerifier(_secret.getEncoded()))){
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
