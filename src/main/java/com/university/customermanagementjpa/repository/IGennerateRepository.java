package com.university.customermanagementjpa.repository;

import java.util.List;

public interface IGennerateRepository<T>{
    List<T> findAll();
    T findById(Long id);
    void save(T t);
    void remove(Long id);
}
