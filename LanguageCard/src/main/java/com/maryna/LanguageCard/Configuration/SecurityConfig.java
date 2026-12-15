package com.maryna.LanguageCard.Configuration;

import com.maryna.LanguageCard.Exceptions.UnauthorizedException;
import com.nimbusds.jose.jwk.source.ImmutableSecret;
import org.springframework.beans.factory.BeanFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpHeaders;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.oauth2.jose.jws.MacAlgorithm;
import org.springframework.security.oauth2.jwt.JwtDecoder;
import org.springframework.security.oauth2.jwt.JwtEncoder;
import org.springframework.security.oauth2.jwt.NimbusJwtDecoder;
import org.springframework.security.oauth2.jwt.NimbusJwtEncoder;
import org.springframework.security.oauth2.server.resource.InvalidBearerTokenException;
import org.springframework.security.web.AuthenticationEntryPoint;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;
import org.springframework.web.cors.CorsConfiguration;
import org.springframework.web.cors.CorsConfigurationSource;
import org.springframework.web.cors.UrlBasedCorsConfigurationSource;
import org.springframework.web.servlet.HandlerExceptionResolver;

import javax.crypto.SecretKey;
import javax.crypto.spec.SecretKeySpec;
import java.nio.charset.StandardCharsets;
import java.util.List;

@Configuration
public class SecurityConfig {
    private final JwtAuthenticationFilter _jwtAuthFilter;
    public SecurityConfig(JwtAuthenticationFilter jwtAuthenticationFilter){
        _jwtAuthFilter = jwtAuthenticationFilter;
    }
    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity httpSecurity, AuthenticationEntryPoint entryPoint){
        return httpSecurity
                .cors(Customizer.withDefaults())
                .sessionManagement(s -> s
                        .sessionCreationPolicy(SessionCreationPolicy.STATELESS))
                .csrf(AbstractHttpConfigurer::disable)
                .authorizeHttpRequests(auth -> auth
                        .requestMatchers("/api/users/login", "/api/users/register").permitAll()
                        //.requestMatchers("/api/users/me").authenticated()
                        .anyRequest().authenticated())
                .addFilterBefore(_jwtAuthFilter, UsernamePasswordAuthenticationFilter.class)
                /*.oauth2ResourceServer(server -> server
                        .jwt(Customizer.withDefaults())
                        .authenticationEntryPoint(entryPoint))*/
                .exceptionHandling(e -> e
                        .authenticationEntryPoint(entryPoint))
                .build();
    }
    @Bean
    public AuthenticationEntryPoint authenticationEntryPoint(BeanFactory beanFactory){
        return ((request, response, authException) -> {
            response.setHeader(HttpHeaders.WWW_AUTHENTICATE, "Bearer");
            var message = authException instanceof InvalidBearerTokenException
            ? "Your session is over! Please, sign in again!"
                    : "Your are not signed in!";
            var resolver = beanFactory.getBean("handlerExceptionResolver", HandlerExceptionResolver.class);
            resolver.resolveException(request, response, null, new UnauthorizedException(message));
        });
    } // 401 error
    /*@Bean
    public JwtDecoder jwtDecoder(SecretKey jwtKey){
        return NimbusJwtDecoder.withSecretKey(jwtKey)
                .macAlgorithm(MacAlgorithm.HS256)
                .build();
    }
    @Bean
    public JwtEncoder jwtEncoder(SecretKey jwtKey){
        return new NimbusJwtEncoder(new ImmutableSecret<>(jwtKey));
    }
    @Bean
    public SecretKey jwtKey(@Value("${jwt.secret}") String secret){
        return new SecretKeySpec(secret.getBytes(StandardCharsets.UTF_8), MacAlgorithm.HS256.getName());
    }*/
    @Bean
    public CorsConfigurationSource corsConfigurationSource(){
        var cors = new CorsConfiguration();
        cors.setAllowedOrigins(List.of("http://localhost:4200"));
        cors.setAllowedMethods(List.of("GET", "POST", "PUT", "DELETE"));
        cors.setAllowedHeaders(List.of("*"));
        var source = new UrlBasedCorsConfigurationSource();
        source.registerCorsConfiguration("/**", cors);
        return source;
    }
}
