package controllers;

import java.util.ArrayList;
import java.util.List;

import models.Course;

public class CourseDaoList implements CrudDao<Course> {

    private List<Course> courses = new ArrayList<>();

    public void save(Course course) {
        courses.add(course);
    }

    public Course findById(int id) {
        for (Course c : courses) {
            if (c.getId() == id) {
                return c;
            }
        }
        return null;
    }

    public List<Course> findAll() {
        return courses;
    }

    public void update(Course course) {
        delete(course.getId());
        save(course);
    }

}
