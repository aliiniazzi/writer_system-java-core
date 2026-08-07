package net.daneshkar.writer_system.repository;


import net.daneshkar.writer_system.entity.Category;
import net.daneshkar.writer_system.repository.base.Persistence;
import net.daneshkar.writer_system.repository.base.PersistenceImpl;

public class CategoryRepository extends PersistenceImpl<Category> {
    public CategoryRepository(Persistence<Category> persistence) {
        super(persistence);
    }
}
