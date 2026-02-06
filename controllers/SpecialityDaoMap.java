package controllers;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import models.Speciality;

public class SpecialityDaoMap implements CrudDao<Speciality> {

    private Map<Integer, Speciality> specialities = new HashMap<>();

    public void save(Speciality speciality) {
        specialities.put(speciality.getId(), speciality);
    }

    public Speciality findById(int id) {
        return specialities.get(id);
    }

    public List<Speciality> findAll() {
        return new ArrayList<>(specialities.values());
    }

    public void update(Speciality speciality) {
        specialities.put(speciality.getId(), speciality);
    }

    public void delete(int id) {
        specialities.remove(id);
    }
}
