package net.daneshkar.writer_system.repository.base;

import net.daneshkar.writer_system.entity.BaseEntity;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class FileRepository<E extends BaseEntity> implements Persistence<E> {

    private final Path file;

    public FileRepository(Path file) {
        this.file = file;
        // * create file
        if (Files.notExists(file)) {
            try {
                Files.createFile(file);
            } catch (IOException e) {
                throw new RuntimeException("failed for create file : " + file, e);
            }
        }
    }


    @Override
    public E save(E entity) {
        if (findById(entity.getId()).isPresent()) throw new RuntimeException("entity already exists");
        List<E> entities = findAll();
        entities.add(entity);
        writeAll(entities);
        return entity;
    }

    @Override
    public void delete(Long id) {
        List<E> allEntities = findAll();
        if (allEntities.removeIf(entity -> entity.getId().equals(id))) {
            writeAll(allEntities);
        }
    }

    @Override
    public List<E> findAll() {

        if (isEmpty()) return new ArrayList<>();

        try (ObjectInputStream objectInputStream = new ObjectInputStream(Files.newInputStream(file))) {
            return (List<E>) objectInputStream.readObject();
        } catch (IOException | ClassNotFoundException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public Optional<E> findById(Long id) {
        return findAll().stream().filter(entity -> entity.getId().equals(id)).findFirst();
    }

    private void writeAll(List<E> entities) {
        try (ObjectOutputStream objectOutputStream = new ObjectOutputStream(Files.newOutputStream(file))) {
            objectOutputStream.writeObject(entities);
        } catch (IOException e) {
            throw new RuntimeException("failed for write file", e);
        }
    }

    private boolean isEmpty() {
        try {
            return Files.size(file) == 0;
        } catch (IOException e) {
            throw new RuntimeException("failed for check file", e);
        }
    }
}
