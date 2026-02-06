package controllers;

import java.util.ArrayList;
import java.util.List;

import models.Speciality;

public class SpecialityDaoList implements CrudDao<Speciality> {

    private List<Speciality> specialities = new ArrayList<>();

    public void save(Speciality speciality) {
        specialities.add(speciality);
    }

    public Speciality findById(int id) {
        for (Speciality s : specialities) {
            if (s.getId() == id) {
                return s;
            }
        }
        return null;
    }

    public List<Speciality> findAll() {
        return specialities;
    }

    public void update(Speciality speciality) {
        delete(speciality.getId());
        save(speciality);
    }

}
