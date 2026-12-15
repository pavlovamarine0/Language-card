package com.maryna.LanguageCard.Services;

import com.maryna.LanguageCard.Models.CardModel;
import com.maryna.LanguageCard.DTOs.Users.LoginResponseDto;
import com.maryna.LanguageCard.Models.UserModel;
import com.maryna.LanguageCard.Repositories.UserRepository;
import org.apache.coyote.BadRequestException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Base64;
import java.util.List;
import java.util.Random;

@Service
public class UserService {
    private final UserRepository _userRepository;
    private final JWTService _jwt;
    private final CurrentUserService _currentUserService;
    public UserService(UserRepository userRepository, JWTService jwt, CurrentUserService currentUserService){
        _userRepository = userRepository;
        _jwt = jwt;
        _currentUserService = currentUserService;
    }
   @Transactional
    public void create(UserModel userModel) throws BadRequestException {
       var existingUser = _userRepository.getByEmail(userModel.getEmail());
       if(existingUser != null){
           throw new BadRequestException("The email exists!");
       }
        _userRepository.create(userModel);
    }
    public LoginResponseDto loginUser(UserModel userModel) throws  BadRequestException{
        var existingUser = _userRepository.getByEmail(userModel.getEmail());
        if(existingUser == null){
            throw new BadRequestException("The wrong email or password!");
        }
        if(!userModel.getPassword().equals(existingUser.getPassword())) {
            throw new BadRequestException("The wrong email or password!");
        };
        /*Random random = new Random();
        byte[] bytes = new byte[32];
        random.nextBytes(bytes);
        var token = Base64.getUrlEncoder().encodeToString(bytes);
        return new LoginResponseDto(existingUser.getId(), token);*/
        var token = _jwt.create(existingUser.getId());
        return new LoginResponseDto(existingUser.getId(), token);
    }
    @Transactional
    public int update(UserModel userModel) throws BadRequestException{
        if(!_userRepository.exists(userModel.getId())){
            throw new BadRequestException("There is no such a user!");
        }
        return _userRepository.update(userModel);
    }
    public void delete(int id) throws BadRequestException{
        if(!_userRepository.exists(id)){
            throw new BadRequestException("There is no such a user!");
        }
        _userRepository.delete(id);
    }
    public List<UserModel> getAll(){
        return _userRepository.getAll();
    }
    public UserModel getMe(int userId) throws BadRequestException{
        if(!_userRepository.exists(userId)){
            throw new BadRequestException("There is no such a user!");
        }
        return _userRepository.getMe(userId);
    }
    public List<CardModel> getAllCards() throws BadRequestException{
        int userId = _currentUserService.getCurrentUserId();
        if(!_userRepository.exists(userId)){
            throw new BadRequestException("There is no such a user!");
        }
        return _userRepository.getAllCards(userId);
    }
}
