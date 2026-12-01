package com.maryna.LanguageCard.Controllers;

import com.maryna.LanguageCard.Models.CardModel;
import com.maryna.LanguageCard.DTOs.Users.LoginResponseDto;
import com.maryna.LanguageCard.Models.UserModel;
import com.maryna.LanguageCard.Services.JWTService;
import com.maryna.LanguageCard.Services.UserService;
import org.apache.coyote.BadRequestException;
import org.springframework.http.HttpHeaders;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/users")
public class UsersController {
    private final UserService _userService;
    private  final JWTService _jwtService;
    public UsersController(UserService userService, JWTService jwtService){
        _userService = userService;
        _jwtService = jwtService;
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
    @DeleteMapping("/{id}")
    public void deleteUser(int id) throws BadRequestException{
        _userService.delete(id);
    }
    @GetMapping()
    public List<UserModel> getUsers() {
        return _userService.getAll();
    }

    @GetMapping("/me")
    public UserModel getMe(@RequestHeader (value = HttpHeaders.AUTHORIZATION) String token)throws BadRequestException{
       var userId = _jwtService.verify(token);
        if(userId == 0){
           throw new BadRequestException("The token is not valid!");
       }
        return _userService.getMe(userId);
    }
    @GetMapping("/{userId}/cards")
    public List<CardModel> getAllCards(int userId)throws BadRequestException{
        return _userService.getAllCards(userId);
    }

}
