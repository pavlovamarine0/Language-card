package com.maryna.LanguageCard.Configuration;

import com.maryna.LanguageCard.Services.JWTService;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;
import java.util.Collections;

/*@Component
public class JwtAuthenticationFilter extends OncePerRequestFilter {
    private final JWTService _jwtService;
    public JwtAuthenticationFilter(JWTService jwt){
        _jwtService = jwt;
    }
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain)
            throws
            ServletException, IOException {
        String authHeader = request.getHeader("Authorization");
        if(authHeader != null && authHeader.startsWith("Bearer ")){
            var authentication = new UsernamePasswordAuthenticationToken(_jwtService.
                    verify(authHeader.substring(7)), null, Collections.emptyList());
            SecurityContextHolder.getContext().setAuthentication(authentication);
        }
        filterChain.doFilter(request, response);
    }
}*/
