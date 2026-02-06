package controllers;

import java.util.ArrayList;
import java.util.List;

import models.Teacher;

public class TeacherDaoList implements CrudDao<Teacher> {

    private List<Teacher> teachers = new ArrayList<>();

    public void save(Teacher teacher) {
        teachers.add(teacher);
    }

    public Teacher findById(int id) {
        for (Teacher t : teachers) {
            if (t.getId() == id) {
                return t;
            }
        }
        return null;
    }

    public List<Teacher> findAll() {
        return teachers;
    }

    public void update(Teacher teacher) {
        delete(teacher.getId());
        save(teacher);
    }

}
