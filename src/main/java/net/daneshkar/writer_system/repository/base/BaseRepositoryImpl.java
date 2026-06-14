package net.daneshkar.writer_system.repository.base;


import net.daneshkar.writer_system.data_base.Database;
import net.daneshkar.writer_system.entity.BaseEntity;
import net.daneshkar.writer_system.exeption.RepositoryException;

import java.util.Optional;
import java.util.Set;

public class BaseRepositoryImpl<E extends BaseEntity> implements BaseRepository<E> {

    private final Database<E> database;

    public BaseRepositoryImpl(Database<E> database) {
        this.database = database;
    }

    public Database<E> getDatabase() {
        return database;
    }

    // methods
    @Override
    public Boolean save(E entity) {
        return database.table.add(entity);
    }

    @Override
    public Boolean delete(Long id) {

        // for solution
        E entityTarget = null;
        for (E entity : database.table) {
            if (entity.getId().equals(id)) {
                entityTarget = entity;
            }
        }
        return database.table.remove(entityTarget);

        // ?stream
/*        Optional<E> target = entities.stream().filter(entity -> entity.getId().equals(id)).findFirst();
        if (target.isPresent()) {
            entities.remove(target.get());
            return true;
        }else {
            return false;
        }*/

    }


    @Override
    public Set<E> findAll() {
        return database.table;
    }

    @Override
    public Optional<E> findById(Long id) {

        // for solution
        Optional<E> entityTarget = Optional.empty();
        for (E entity : database.table) {
            if (entity.getId().equals(id)) {
                entityTarget = Optional.of(entity);
            }
        }
//      return Optional.of(entityTarget);
        return entityTarget;


        // ?stream
//        return entities.stream().filter(element -> element.getId().equals(id)).findFirst();
    }


    @Override
    public Boolean update(E entity, Long id) {
        E e = this.findById(id).orElseThrow(() -> new RepositoryException("Entity not found"));
        database.table.remove(e);
        return database.table.add(entity);
    }
}
