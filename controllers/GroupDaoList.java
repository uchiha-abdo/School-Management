package controllers;

import java.util.ArrayList;
import java.util.List;

import models.Group;

public class GroupDaoList implements CrudDao<Group> {

    private List<Group> groups = new ArrayList<>();

    public void save(Group group) {
        groups.add(group);
    }

    public Group findById(int id) {
        for (Group g : groups) {
            if (g.getId() == id) {
                return g;
            }
        }
        return null;
    }

    public List<Group> findAll() {
        return groups;
    }

    public void update(Group group) {
        delete(group.getId());
        save(group);
    }
    
}