package com.maryna.LanguageCard.Configuration;

import com.nimbusds.jose.jwk.source.ImmutableSecret;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.security.oauth2.jose.jws.MacAlgorithm;
import org.springframework.security.oauth2.jwt.JwtDecoder;
import org.springframework.security.oauth2.jwt.JwtEncoder;
import org.springframework.security.oauth2.jwt.NimbusJwtDecoder;
import org.springframework.security.oauth2.jwt.NimbusJwtEncoder;
import org.springframework.stereotype.Component;

import javax.crypto.SecretKey;
import javax.crypto.spec.SecretKeySpec;
import java.nio.charset.StandardCharsets;

@Component
public class JwtConfig {
    /*@Bean
    public JwtDecoder jwtDecoder(SecretKey jwtKey){
        return NimbusJwtDecoder.withSecretKey(jwtKey)
                .macAlgorithm(MacAlgorithm.HS256)
                .build();
    }*/
    @Bean
    public JwtEncoder jwtEncoder(SecretKey jwtKey){
        return new NimbusJwtEncoder(new ImmutableSecret<>(jwtKey));
    }
    @Bean
    public SecretKey jwtKey(@Value("${jwt.secret}") String secret){
        return new SecretKeySpec(secret.getBytes(StandardCharsets.UTF_8), MacAlgorithm.HS256.getName());
    }
}
