package service;

import java.util.List;

import controllers.CrudDao;
import models.Speciality;

public class SpecialityService {
	private CrudDao<Speciality> dao;

    public SpecialityService(CrudDao<Speciality> dao) {
        this.dao = dao;
    }

    public void addSpeciality(Speciality speciality) {
        dao.save(speciality);
    }

    public Speciality getSpeciality(int id) {
        return dao.findById(id);
    }

    public List<Speciality> getAllSpecialities() {
        return dao.findAll();
    }

    public void updateSpeciality(Speciality speciality) {
        dao.update(speciality);
    }

    public void deleteSpeciality(int id) {
        dao.delete(id);
    }
}
