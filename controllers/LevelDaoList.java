package controllers;

import java.util.ArrayList;
import java.util.List;

import models.Level;

public class LevelDaoList implements CrudDao<Level> {

    private List<Level> levels = new ArrayList<>();

    public void save(Level level) {
        levels.add(level);
    }

    public Level findById(int id) {
        for (Level l : levels) {
            if (l.getId() == id) {
                return l;
            }
        }
        return null;
    }

    public List<Level> findAll() {
        return levels;
    }

    public void update(Level level) {
        delete(level.getId());
        save(level);
    }
    
}
