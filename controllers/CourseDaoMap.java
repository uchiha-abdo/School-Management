package controllers;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import models.Course;

public class CourseDaoMap implements CrudDao<Course> {

    private Map<Integer, Course> courses = new HashMap<>();

    public void save(Course course) {
        courses.put(course.getId(), course);
    }

    public Course findById(int id) {
        return courses.get(id);
    }

    public List<Course> findAll() {
        return new ArrayList<>(courses.values());
    }

    public void update(Course course) {
        courses.put(course.getId(), course);
    }

    public void delete(int id) {
        courses.remove(id);
    }
}
