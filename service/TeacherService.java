package service;

import java.util.List;

import controllers.CrudDao;
import models.Teacher;

public class TeacherService {
	private CrudDao<Teacher> dao;

    public TeacherService(CrudDao<Teacher> dao) {
        this.dao = dao;
    }

    public void addTeacher(Teacher teacher) {
        dao.save(teacher);
    }

    public Teacher getTeacher(int id) {
        return dao.findById(id);
    }

    public List<Teacher> getAllTeachers() {
        return dao.findAll();
    }

    public void updateTeacher(Teacher teacher) {
        dao.update(teacher);
    }

    public void deleteTeacher(int id) {
        dao.delete(id);
    }
}
