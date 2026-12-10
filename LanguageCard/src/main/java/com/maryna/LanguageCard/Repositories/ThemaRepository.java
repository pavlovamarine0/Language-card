package com.maryna.LanguageCard.Repositories;

import com.maryna.LanguageCard.Controllers.ThemasController;
import com.maryna.LanguageCard.Models.ThemaModel;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.jdbc.core.simple.JdbcClient;
import org.springframework.jdbc.support.GeneratedKeyHolder;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ThemaRepository {
    private final JdbcClient _jdbc;
    private  static final Logger logger = LoggerFactory.getLogger(ThemasController.class);
    public ThemaRepository(JdbcClient jdbc){
        _jdbc = jdbc;
    }

    public Boolean exists(int themaId){
        var count = _jdbc.sql("SELECT COUNT(*) FROM themes WHERE ID = :id")
                .param("id", themaId)
                .query(Integer.class)
                .single();
        return count == 1;
    }
    /*public List<ThemaModel> getAll() {
        return _jdbc.sql("SELECT * FROM THEMES")
                .query(ThemaModel.class)
                .list();
    }*/
    public List<ThemaModel> getAllThemes(int userId) {
        return _jdbc.sql("SELECT * FROM THEMES WHERE USERID = :userId")
                .param("userId", userId)
                .query(ThemaModel.class)
                .list();
    }
    public Optional<ThemaModel> getById(int id) {
        return _jdbc.sql("SELECT * FROM THEMES WHERE ID = :id")
                .param("id", id)
                .query(ThemaModel.class)
                .optional();
    }
    public ThemaModel create(String name, int userId) {
        var keyHolder = new GeneratedKeyHolder();
        logger.info("UserId: {}", userId);
        _jdbc.sql("INSERT INTO THEMES(NAME, USERID) VALUES(:name, :userId) returning id")
                .param("name",name)
                .param("userId", userId)
                .update(keyHolder);
        var id = ((Number)keyHolder.getKeys().get("id")).intValue();
        ThemaModel themaModel = new ThemaModel();
        themaModel.setId(id);
        themaModel.setName(name);
        themaModel.setUserId(userId);
        return themaModel;
    }
    public ThemaModel update(ThemaModel themaModel){
        _jdbc.sql("UPDATE THEMES SET NAME = :name WHERE ID = :id")
                .param("name", themaModel.getName())
                .param("id", themaModel.getId())
                .update();
        return themaModel;
    }
    public int select(ThemaModel themaModel){
        var count = _jdbc.sql("SELECT COUNT(*) FROM themes WHERE ID = :id")
                .param("id", themaModel.getId())
                .query(Integer.class)
                .single();
        return count;
    }
    public void delete(int id){
        _jdbc.sql("DELETE FROM THEMES WHERE ID = :id")
                .param("id", id)
                .update();
    }

}
