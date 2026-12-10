package com.maryna.LanguageCard.Controllers;

import com.maryna.LanguageCard.Models.ThemaModel;
import com.maryna.LanguageCard.Services.ThemaService;
import org.apache.coyote.BadRequestException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@RestController
@RequestMapping("/api/themas")
public class ThemasController {
    private final ThemaService _themaService;
    private  static final Logger logger = LoggerFactory.getLogger(ThemasController.class);
    public ThemasController(ThemaService themaService) {
        _themaService = themaService;
    }

    /*@GetMapping()
    public List<ThemaModel> getThemas() {
        return _themaService.getAll();
    }*/

    @GetMapping()
    public List<ThemaModel> getAllThemas(@AuthenticationPrincipal Jwt jwt)throws BadRequestException {
        logger.info("UserId: {}", jwt.getSubject());
        return _themaService.getAllThemes(Integer.parseInt(jwt.getSubject()));
    }

    @GetMapping("/{id}")
    public ThemaModel getThema(int id) throws BadRequestException {
        return _themaService.getById(id);
    }

    @PostMapping()
    public ThemaModel createThema(@RequestBody ThemaModel themaModel) {
        return _themaService.create(themaModel.getName(), themaModel.getUserId());
    }

    @PutMapping()
    public ThemaModel updateThema(@RequestBody ThemaModel themaModel) throws BadRequestException {
        return _themaService.update(themaModel);
    }

    @DeleteMapping("/{id}")
    public void deleteThema(@PathVariable int id)throws BadRequestException {
        _themaService.delete(id);
    }
}
