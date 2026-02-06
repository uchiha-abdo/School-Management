package service;

import java.util.List;

import controllers.CrudDao;
import models.Role;

public class RoleService {
	private CrudDao<Role> dao;

    public RoleService(CrudDao<Role> dao) {
        this.dao = dao;
    }

    public void addRole(Role role) {
        dao.save(role);
    }

    public Role getRole(int id) {
        return dao.findById(id);
    }

    public List<Role> getAllRoles() {
        return dao.findAll();
    }

    public void updateRole(Role role) {
        dao.update(role);
    }

    public void deleteRole(int id) {
        dao.delete(id);
    }

}
