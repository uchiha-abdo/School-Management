package service;

import java.util.List;

import controllers.CrudDao;
import models.Student;


public class StudentService {

	private CrudDao<Student> dao;

    public StudentService(CrudDao<Student> dao) {
        this.dao = dao;
    }

    public void add(Student s) {
    	dao.save(s); 
    	}

    public Student get(int id) {
    	return dao.findById(id); 
    	}

    public List<Student> getAll() {
    	return dao.findAll(); 
    	}

    public void update(Student s) {
    	dao.update(s); 
    	}

    public void delete(int id) {
    	dao.delete(id); 
    	}
}
