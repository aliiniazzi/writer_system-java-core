package net.daneshkar.writer_system.service;

import net.daneshkar.writer_system.entity.Category;
import net.daneshkar.writer_system.exeption.BusinessException;

import java.util.Set;

public interface CategoryService {
    Boolean addCategory(Category category);
    Category findById(Long categoryId) throws BusinessException;
    Set<Category> findAll();
}
