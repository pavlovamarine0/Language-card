package com.maryna.LanguageCard.Services;

import com.maryna.LanguageCard.Controllers.ThemasController;
import com.maryna.LanguageCard.Models.ThemaModel;
import com.maryna.LanguageCard.Repositories.ThemaCardRepository;
import com.maryna.LanguageCard.Repositories.ThemaRepository;
import com.maryna.LanguageCard.Repositories.UserRepository;
import org.apache.coyote.BadRequestException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
public class ThemaService {
    private final ThemaRepository _themaRepository;
    private  final ThemaCardRepository _themaCardRepository;
    private final UserRepository _userRepository;
    private final CurrentUserService _currentUserService;
    private  static final Logger logger = LoggerFactory.getLogger(ThemasController.class);
    public ThemaService(ThemaRepository themaRepository, ThemaCardRepository themaCardRepository, UserRepository userRepository,
                        CurrentUserService currentUserService) {
        _themaRepository = themaRepository;
        _themaCardRepository = themaCardRepository;
        _userRepository = userRepository;
        _currentUserService = currentUserService;
    }
    /*public List<ThemaModel> getAll() {
        return _themaRepository.getAll();
    }*/

    public ThemaModel getById(int id)throws BadRequestException {
        var thema = _themaRepository.getById(id);
        if(thema.isEmpty()){
            throw new BadRequestException("There is no such a theme!");
        }
        return thema.get();
    }
    public List<ThemaModel> getAllThemes() throws BadRequestException{
        int userId = _currentUserService.getUserId();
        return _themaRepository.getAllThemes(userId);
    }

    public ThemaModel create(String name) {
        int userId = _currentUserService.getUserId();
        logger.info("UserId: {}", userId);
        var thema = _themaRepository.create(name, userId);
        return thema;
    }

    public ThemaModel update(ThemaModel themaModel)throws BadRequestException{
        var count = _themaRepository.select(themaModel);
        if(count == 0){
            throw new BadRequestException("There is no such a theme!");
        }
        _themaRepository.update(themaModel);
        return getById(themaModel.getId());
    }

    public void delete(int id)throws BadRequestException{
        if(_themaCardRepository.exists(id)){
            throw new BadRequestException("This theme has cards!");
        }
        _themaRepository.delete(id);
    }
}
