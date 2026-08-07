package net.daneshkar.writer_system.service;

import net.daneshkar.writer_system.entity.Category;
import net.daneshkar.writer_system.exeption.BusinessException;

import java.util.List;

public interface CategoryService {

    Category addCategory(Category category);

    Category findById(Long categoryId) throws BusinessException;

    List<Category> findAll();
}