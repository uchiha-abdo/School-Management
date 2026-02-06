package service;

import java.util.List;

import controllers.CrudDao;
import models.Subject;

public class SubjectService {
	private CrudDao<Subject> dao;

    public SubjectService(CrudDao<Subject> dao) {
        this.dao = dao;
    }

    public void addSubject(Subject subject) {
        dao.save(subject);
    }

    public Subject getSubject(int id) {
        return dao.findById(id);
    }

    public List<Subject> getAllSubjects() {
        return dao.findAll();
    }

    public void updateSubject(Subject subject) {
        dao.update(subject);
    }

    public void deleteSubject(int id) {
        dao.delete(id);
    }
}
