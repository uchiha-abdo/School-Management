package controllers;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import models.Role;

public class RoleDaoMap implements CrudDao<Role> {

    private Map<Integer, Role> roles = new HashMap<>();

    public void save(Role role) {
        roles.put(role.getId(), role);
    }

    public Role findById(int id) {
        return roles.get(id);
    }

    public List<Role> findAll() {
        return new ArrayList<>(roles.values());
    }

    public void update(Role role) {
        roles.put(role.getId(), role);
    }

    public void delete(int id) {
        roles.remove(id);
    }
}
