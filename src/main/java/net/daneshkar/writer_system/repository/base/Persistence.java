package net.daneshkar.writer_system.repository.base;


import net.daneshkar.writer_system.entity.BaseEntity;
import java.util.List;
import java.util.Optional;

public interface Persistence<E extends BaseEntity> {
    E save(E entity);

    void delete(Long id);

    List<E> findAll();

    Optional<E> findById(Long id);

}
