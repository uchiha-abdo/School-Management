package controllers;

import java.util.ArrayList;
import java.util.List;

import models.Subject;

public class SubjectDaoList implements CrudDao<Subject> {

    private List<Subject> subjects = new ArrayList<>();

    public void save(Subject subject) {
        subjects.add(subject);
    }

    public Subject findById(int id) {
        for (Subject s : subjects) {
            if (s.getId() == id) {
                return s;
            }
        }
        return null;
    }

    public List<Subject> findAll() {
        return subjects;
    }

    public void update(Subject subject) {
        delete(subject.getId());
        save(subject);
    }

}
