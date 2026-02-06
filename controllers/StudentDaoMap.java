package controllers;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import models.Student;

public class StudentDaoMap implements CrudDao<Student> {

    private Map<Integer, Student> data = new HashMap<>();

    public void save(Student s) {
    	data.put(s.getId(), s); 
    	}

    public Student findById(int id) {
    	return data.get(id); 
    	}

    public List<Student> findAll() {
    	return new ArrayList<>(data.values()); 
    	}

    public void update(Student s) {
    	data.put(s.getId(), s); 
    	}

    public void delete(int id) {
    	data.remove(id); 
    	}
}
