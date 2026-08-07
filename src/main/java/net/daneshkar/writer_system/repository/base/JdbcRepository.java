package net.daneshkar.writer_system.repository.base;

import net.daneshkar.writer_system.entity.BaseEntity;

import java.util.List;
import java.util.Optional;
import java.util.Set;

public class JdbcRepository<E extends BaseEntity> implements Persistence<E> {

    // private final Connection connection;

    @Override
    public E save(E entity) {
        return null;
    }

    @Override
    public void delete(Long id) {

    }

    @Override
    public List<E> findAll() {
        return List.of();
    }

    @Override
    public Optional<E> findById(Long id) {
        return Optional.empty();
    }


}
