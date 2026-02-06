package service;

import java.util.List;

import controllers.CrudDao;
import models.Course;

public class CourseService {
	private CrudDao<Course> dao;

    public CourseService(CrudDao<Course> dao) {
        this.dao = dao;
    }

    public void addCourse(Course course) {
        dao.save(course);
    }

    public Course getCourse(int id) {
        return dao.findById(id);
    }

    public List<Course> getAllCourses() {
        return dao.findAll();
    }

    public void updateCourse(Course course) {
        dao.update(course);
    }

    public void deleteCourse(int id) {
        dao.delete(id);
    }
}
