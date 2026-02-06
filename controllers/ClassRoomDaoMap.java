package controllers;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import models.ClassRoom;

public class ClassRoomDaoMap implements CrudDao<ClassRoom>{
	private Map<Integer, ClassRoom> classRooms = new HashMap<>();

    public void save(ClassRoom classRoom) {
        classRooms.put(classRoom.getId(), classRoom);
    }

    public ClassRoom findById(int id) {
        return classRooms.get(id);
    }

    public List<ClassRoom> findAll() {
        return new ArrayList<>(classRooms.values());
    }

    public void update(ClassRoom classRoom) {
        classRooms.put(classRoom.getId(), classRoom);
    }

    public void delete(int id) {
        classRooms.remove(id);
    }

}
