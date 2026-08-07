package net.daneshkar.writer_system.repository.base;


import net.daneshkar.writer_system.data_base.Database;
import net.daneshkar.writer_system.entity.BaseEntity;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class InMemoryRepository<E extends BaseEntity> implements Persistence<E> {

    // * Set DataBase
    private final Database<E> database;

    // constructor
    public InMemoryRepository(Database<E> database) {
        this.database = database;
    }


    // methods
    @Override
    public E save(E entity) {
        database.table.add(entity);
        return entity;
    }

    @Override
    public void delete(Long id) {
        findById(id).ifPresent(entity -> database.table.remove(entity));
    }


    @Override
    public List<E> findAll() {
        return new ArrayList<>(database.table);
    }

    @Override
    public Optional<E> findById(Long id) {
        return database.table.stream().filter(element -> element.getId().equals(id)).findFirst();
    }


}
