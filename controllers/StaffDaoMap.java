package controllers;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import models.Staff;

public class StaffDaoMap implements CrudDao<Staff> {

    private Map<Integer, Staff> staffs = new HashMap<>();

    public void save(Staff staff) {
        staffs.put(staff.getId(), staff);
    }

    public Staff findById(int id) {
        return staffs.get(id);
    }

    public List<Staff> findAll() {
        return new ArrayList<>(staffs.values());
    }

    public void update(Staff staff) {
        staffs.put(staff.getId(), staff);
    }

    public void delete(int id) {
        staffs.remove(id);
    }
}
