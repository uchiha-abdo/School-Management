package controllers;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import models.Teacher;

public class TeacherDaoMap implements CrudDao<Teacher> {

    private Map<Integer, Teacher> teachers = new HashMap<>();

    public void save(Teacher teacher) {
        teachers.put(teacher.getId(), teacher);
    }

    public Teacher findById(int id) {
        return teachers.get(id);
    }

    public List<Teacher> findAll() {
        return new ArrayList<>(teachers.values());
    }

    public void update(Teacher teacher) {
        teachers.put(teacher.getId(), teacher);
    }

    public void delete(int id) {
        teachers.remove(id);
    }
}

