package com.maryna.LanguageCard.Controllers;

import com.maryna.LanguageCard.Models.CardModel;
import com.maryna.LanguageCard.DTOs.Users.LoginResponseDto;
import com.maryna.LanguageCard.Models.UserModel;
import com.maryna.LanguageCard.Services.CurrentUserService;
import com.maryna.LanguageCard.Services.JWTService;
import com.maryna.LanguageCard.Services.UserService;
import org.apache.coyote.BadRequestException;
import org.springframework.http.HttpHeaders;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/users")
public class UsersController {
    private final UserService _userService;
    private  final JWTService _jwtService;
    private final CurrentUserService _currentUserService;
    public UsersController(UserService userService, JWTService jwtService, CurrentUserService currentUserService){
        _userService = userService;
        _jwtService = jwtService;
        _currentUserService = currentUserService;
    }
    @PostMapping("/register")
    public void createUser(@RequestBody UserModel userModel) throws BadRequestException{
        _userService.create(userModel);
    }
    @PostMapping("/login")
    public LoginResponseDto loginUser(@RequestBody UserModel userModel) throws BadRequestException{
        return _userService.loginUser(userModel);
    }
    @PutMapping("/me")
    public int updateUser(@RequestBody UserModel userModel) throws BadRequestException{
        return _userService.update(userModel);
    }
    /*@DeleteMapping("/{id}")
    public void deleteUser(int id) throws BadRequestException{
        _userService.delete(id);
    }*/
    @GetMapping()
    public List<UserModel> getUsers() {
        return _userService.getAll();
    }

    @GetMapping("/me")
    public UserModel getMe(@AuthenticationPrincipal Jwt jwt)throws BadRequestException{
        return _userService.getMe(Integer.parseInt(jwt.getSubject()));
    }
    @GetMapping("/cards")
    public List<CardModel> getAllCards()throws BadRequestException{
        return _userService.getAllCards();
    }

}
