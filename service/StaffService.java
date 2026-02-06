package service;

import java.util.List;

import controllers.CrudDao;
import models.Staff;

public class StaffService {
	private CrudDao<Staff> dao;

    public StaffService(CrudDao<Staff> dao) {
        this.dao = dao;
    }

    public void addStaff(Staff staff) {
        dao.save(staff);
    }

    public Staff getStaff(int id) {
        return dao.findById(id);
    }

    public List<Staff> getAllStaffs() {
        return dao.findAll();
    }

    public void updateStaff(Staff staff) {
        dao.update(staff);
    }

    public void deleteStaff(int id) {
        dao.delete(id);
    }
}
