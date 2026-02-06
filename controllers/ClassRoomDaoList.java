package controllers;

import java.util.ArrayList;
import java.util.List;

import models.ClassRoom;

public class ClassRoomDaoList implements CrudDao<ClassRoom>{
	private List<ClassRoom> classRooms = new ArrayList<>();

    public void save(ClassRoom classRoom) {
        classRooms.add(classRoom);
    }

    public ClassRoom findById(int id) {
        for (ClassRoom c : classRooms) {
            if (c.getId() == id) {
                return c;
            }
        }
        return null;
    }

    public List<ClassRoom> findAll() {
        return classRooms;
    }

    public void update(ClassRoom classRoom) {
        delete(classRoom.getId());
        save(classRoom);
    }

    
}
