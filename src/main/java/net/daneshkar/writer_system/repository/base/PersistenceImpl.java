package net.daneshkar.writer_system.repository.base;

import net.daneshkar.writer_system.entity.BaseEntity;

import java.util.List;
import java.util.Optional;

public class PersistenceImpl<E extends BaseEntity> implements Persistence<E> {

    // deligation
    protected final Persistence<E> storage;

    public PersistenceImpl(Persistence<E> storage) {
        this.storage = storage;
    }

    @Override
    public E save(E entity) {
        return storage.save(entity);
    }

    @Override
    public void delete(Long id) {
        storage.delete(id);
    }

    @Override
    public List<E> findAll() {
        return storage.findAll();
    }

    @Override
    public Optional<E> findById(Long id) {
        return storage.findById(id);
    }


}
