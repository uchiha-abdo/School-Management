package controllers;

import java.util.List;

public interface CrudDao<T>  {
	void save(T obj);
    T findById(int id);
    List<T> findAll();
    void update(T obj);
    void delete(int id);
}
