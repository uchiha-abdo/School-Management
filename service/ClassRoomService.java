package service;

import java.util.List;

import controllers.CrudDao;
import models.ClassRoom;

public class ClassRoomService {
	private CrudDao<ClassRoom> dao;

    public ClassRoomService(CrudDao<ClassRoom> dao) {
        this.dao = dao;
    }

    public void addClassRoom(ClassRoom classRoom) {
        dao.save(classRoom);
    }

    public ClassRoom getClassRoom(int id) {
        return dao.findById(id);
    }

    public List<ClassRoom> getAllClassRooms() {
        return dao.findAll();
    }

    public void updateClassRoom(ClassRoom classRoom) {
        dao.update(classRoom);
    }

    public void deleteClassRoom(int id) {
        dao.delete(id);
    }
}
