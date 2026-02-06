package controllers;

import java.util.ArrayList;
import java.util.List;

import models.Staff;

public class StaffDaoList implements CrudDao<Staff> {

    private List<Staff> staffs = new ArrayList<>();

    public void save(Staff staff) {
        staffs.add(staff);
    }

    public Staff findById(int id) {
        for (Staff s : staffs) {
            if (s.getId() == id) {
                return s;
            }
        }
        return null;
    }

    public List<Staff> findAll() {
        return staffs;
    }

    public void update(Staff staff) {
        delete(staff.getId());
        save(staff);
    }

}
