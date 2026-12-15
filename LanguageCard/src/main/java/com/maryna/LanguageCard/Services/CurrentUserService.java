package com.maryna.LanguageCard.Services;

import com.nimbusds.jwt.JWT;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.stereotype.Service;

@Service
public class CurrentUserService {
    private Jwt findToken(){
        var authentication = SecurityContextHolder.getContext().getAuthentication();
        return authentication != null && authentication.getPrincipal() instanceof Jwt jwt
                ? jwt
                : null;
    }
    public int getCurrentUserId(){
        var jwt = findToken();
        return jwt != null ? Integer.parseInt(jwt.getSubject()) : 0;
    }
}
