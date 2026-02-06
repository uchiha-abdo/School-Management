package controllers;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import models.Parent;

public class ParentDaoMap implements CrudDao<Parent> {

    private Map<Integer, Parent> parents = new HashMap<>();

    public void save(Parent parent) {
        parents.put(parent.getId(), parent);
    }

    public Parent findById(int id) {
        return parents.get(id);
    }

    public List<Parent> findAll() {
        return new ArrayList<>(parents.values());
    }

    public void update(Parent parent) {
        parents.put(parent.getId(), parent);
    }

    public void delete(int id) {
        parents.remove(id);
    }
}

