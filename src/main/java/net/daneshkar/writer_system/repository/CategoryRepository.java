package net.daneshkar.writer_system.repository;


import net.daneshkar.writer_system.data_base.Database;
import net.daneshkar.writer_system.entity.Category;
import net.daneshkar.writer_system.repository.base.BaseRepositoryImpl;

public class CategoryRepository extends BaseRepositoryImpl<Category> {
    public CategoryRepository(Database<Category> entities) {
        super(entities);
    }
}
