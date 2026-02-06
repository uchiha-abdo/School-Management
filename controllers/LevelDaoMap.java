package controllers;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import models.Level;

public class LevelDaoMap implements CrudDao<Level> {

    private Map<Integer, Level> levels = new HashMap<>();

    public void save(Level level) {
        levels.put(level.getId(), level);
    }

    public Level findById(int id) {
        return levels.get(id);
    }

    public List<Level> findAll() {
        return new ArrayList<>(levels.values());
    }

    public void update(Level level) {
        levels.put(level.getId(), level);
    }

    public void delete(int id) {
        levels.remove(id);
    }
}
