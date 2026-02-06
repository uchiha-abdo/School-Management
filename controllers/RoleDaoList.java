package controllers;

import java.util.ArrayList;
import java.util.List;

import models.Role;

public class RoleDaoList implements CrudDao<Role> {

    private List<Role> roles = new ArrayList<>();

    public void save(Role role) {
        roles.add(role);
    }

    public Role findById(int id) {
        for (Role r : roles) {
            if (r.getId() == id) {
                return r;
            }
        }
        return null;
    }

    public List<Role> findAll() {
        return roles;
    }

    public void update(Role role) {
        delete(role.getId());
        save(role);
    }

    
}
