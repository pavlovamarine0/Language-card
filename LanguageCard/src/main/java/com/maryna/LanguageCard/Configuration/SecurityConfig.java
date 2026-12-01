package com.maryna.LanguageCard.Configuration;

import com.maryna.LanguageCard.Exceptions.UnauthorizedException;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpHeaders;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.oauth2.server.resource.InvalidBearerTokenException;
import org.springframework.security.web.AuthenticationEntryPoint;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.web.servlet.HandlerExceptionResolver;

@Configuration
public class SecurityConfig {
    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity httpSecurity, AuthenticationEntryPoint entryPoint){
        return httpSecurity
                .authorizeHttpRequests(auth -> auth
                        .requestMatchers("/api/users/me")
                        .authenticated()
                        .anyRequest())
                .oauth2ResourceServer(server -> server
                        .jwt(Customizer.withDefaults())
                        .authenticationEntryPoint(entryPoint))
                .exceptionHandling(e -> e
                        .authenticationEntryPoint(entryPoint))
                .build();
    }
    @Bean
    public AuthenticationEntryPoint authenticationEntryPoint(HandlerExceptionResolver resolver){
        return ((request, response, authException) -> {
            response.setHeader(HttpHeaders.WWW_AUTHENTICATE, "Bearer");
            var message = authException instanceof InvalidBearerTokenException
            ? "Your session is over! Please, sign in again!"
                    : "Your are not signed in!";
            resolver.resolveException(request, response, null, new UnauthorizedException(message));
        });
    }
}
