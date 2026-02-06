package service;

import java.util.List;

import controllers.CrudDao;
import models.Group;

public class GroupService {
	private CrudDao<Group> dao;

    public GroupService(CrudDao<Group> dao) {
        this.dao = dao;
    }

    public void addGroup(Group group) {
        dao.save(group);
    }

    public Group getGroup(int id) {
        return dao.findById(id);
    }

    public List<Group> getAllGroups() {
        return dao.findAll();
    }

    public void updateGroup(Group group) {
        dao.update(group);
    }

    public void deleteGroup(int id) {
        dao.delete(id);
    }
}
