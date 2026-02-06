package service;

import java.util.List;

import controllers.CrudDao;
import models.AcademicClass;

public class AcademicClassService {
	private CrudDao<AcademicClass> dao;

    public AcademicClassService(CrudDao<AcademicClass> dao) {
        this.dao = dao;
    }

    public void add(AcademicClass o) {
    	dao.save(o); 
    }
    public AcademicClass get(int id) {
    	return dao.findById(id); 
    }
    public List<AcademicClass> getAll() {
    	return dao.findAll(); 
    }
    public void update(AcademicClass o) {
    	dao.update(o); 
    }
    public void delete(int id) {
    	dao.delete(id); 
    }
}
