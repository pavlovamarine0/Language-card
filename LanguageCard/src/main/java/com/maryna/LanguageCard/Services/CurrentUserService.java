package com.maryna.LanguageCard.Services;

import com.maryna.LanguageCard.Exceptions.UnauthorizedException;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class CurrentUserService {
    private Optional<Jwt> findToken(){
        var authentication = SecurityContextHolder.getContext().getAuthentication();
        return authentication != null && authentication.getPrincipal() instanceof Jwt jwt
                ? Optional.of(jwt)
                : Optional.empty();
    }
    public Jwt getToken(){
        return findToken().orElseThrow(()->new UnauthorizedException("Your are not signed in!"));
    }
    public int getUserId(){
        return  Integer.parseInt(getToken().getSubject());
    }
}
