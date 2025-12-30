package com.example.miniprojetgestionacademique.dao;

import java.sql.SQLException;
import java.util.List;

public interface crud<T> {
    public void create(T objet) throws SQLException;
    public void update(T objet) throws SQLException;
    public void delete(Integer id) throws SQLException;
    public T getById(Integer id) throws SQLException;
    public List<T> getAll() throws SQLException;
}
