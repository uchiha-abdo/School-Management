package controllers;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import models.Group;

public class GroupDaoMap implements CrudDao<Group> {

    private Map<Integer, Group> groups = new HashMap<>();

    public void save(Group group) {
        groups.put(group.getId(), group);
    }

    public Group findById(int id) {
        return groups.get(id);
    }

    public List<Group> findAll() {
        return new ArrayList<>(groups.values());
    }

    public void update(Group group) {
        groups.put(group.getId(), group);
    }

    public void delete(int id) {
        groups.remove(id);
    }
}

