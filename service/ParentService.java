package service;

import java.util.List;

import controllers.CrudDao;
import models.Parent;

public class ParentService {

	private CrudDao<Parent> dao;

    public ParentService(CrudDao<Parent> dao) {
        this.dao = dao;
    }

    public void addParent(Parent parent) {
        dao.save(parent);
    }

    public Parent getParent(int id) {
        return dao.findById(id);
    }

    public List<Parent> getAllParents() {
        return dao.findAll();
    }

    public void updateParent(Parent parent) {
        dao.update(parent);
    }

    public void deleteParent(int id) {
        dao.delete(id);
    }
}
