package controllers;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import models.AcademicClass;

public class AcademicClassDaoMap implements CrudDao<AcademicClass> {
	private Map<Integer, AcademicClass> map = new HashMap<>();

    public void save(AcademicClass o) {
    	map.put(o.getId(), o); 
    	}
    public AcademicClass findById(int id) {
    	return map.get(id); 
    	}
    public List<AcademicClass> findAll() {
    	return new ArrayList<>(map.values()); 
    	}
    public void update(AcademicClass o) {
    	map.put(o.getId(), o); 
    	}
    public void delete(int id) {
    	map.remove(id); 
    	}
}
