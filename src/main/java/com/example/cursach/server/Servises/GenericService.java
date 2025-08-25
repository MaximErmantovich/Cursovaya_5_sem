package com.example.cursach.server.Servises;
import java.util.List;

public interface GenericService<T> {
    void save(T entity);
    void update(T entity);
    void delete(int id);
    T findById(int id);
    List<T> findAll();
}

