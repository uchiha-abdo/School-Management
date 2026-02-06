package service;

import java.util.List;

import controllers.CrudDao;
import models.Level;

public class LevelService {
	private CrudDao<Level> dao;

    public LevelService(CrudDao<Level> dao) {
        this.dao = dao;
    }

    public void addLevel(Level level) {
        dao.save(level);
    }

    public Level getLevel(int id) {
        return dao.findById(id);
    }

    public List<Level> getAllLevels() {
        return dao.findAll();
    }

    public void updateLevel(Level level) {
        dao.update(level);
    }

    public void deleteLevel(int id) {
        dao.delete(id);
    }
}
