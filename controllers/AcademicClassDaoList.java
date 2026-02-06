package controllers;

import java.util.ArrayList;
import java.util.List;

import models.AcademicClass;

public class AcademicClassDaoList implements CrudDao<AcademicClass> {

	private List<AcademicClass> list = new ArrayList<>();

    public void save(AcademicClass o) {
    	list.add(o); 
    	}
    
    
    
}
