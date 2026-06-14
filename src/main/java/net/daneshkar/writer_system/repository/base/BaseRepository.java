package net.daneshkar.writer_system.repository.base;


import net.daneshkar.writer_system.entity.BaseEntity;

import java.util.Optional;
import java.util.Set;

public interface BaseRepository<E extends BaseEntity> {
    Boolean save(E entity);

    Boolean delete(Long id);

    Set<E> findAll();

    Optional<E> findById(Long id);

    Boolean update(E entity, Long id);
}
