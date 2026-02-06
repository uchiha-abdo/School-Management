package controllers;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import models.Subject;

public class SubjectDaoMap implements CrudDao<Subject> {

    private Map<Integer, Subject> subjects = new HashMap<>();

    public void save(Subject subject) {
        subjects.put(subject.getId(), subject);
    }

    public Subject findById(int id) {
        return subjects.get(id);
    }

    public List<Subject> findAll() {
        return new ArrayList<>(subjects.values());
    }

    public void update(Subject subject) {
        subjects.put(subject.getId(), subject);
    }

    public void delete(int id) {
        subjects.remove(id);
    }
}
