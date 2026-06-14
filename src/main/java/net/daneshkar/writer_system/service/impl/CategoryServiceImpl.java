package net.daneshkar.writer_system.service.impl;


import net.daneshkar.writer_system.entity.Category;
import net.daneshkar.writer_system.exeption.BusinessException;
import net.daneshkar.writer_system.repository.CategoryRepository;
import net.daneshkar.writer_system.service.CategoryService;

import java.util.Set;

public class CategoryServiceImpl implements CategoryService {

    // dependency injection
    private final CategoryRepository repository;

    // constructor
    public CategoryServiceImpl(CategoryRepository repository) {
        this.repository = repository;
    }

    @Override
    public Boolean addCategory(Category category) {
        return repository.save(category);
    }


    @Override
    public Category findById(Long categoryId) throws BusinessException {
        return repository.findById(categoryId).orElseThrow(() -> new BusinessException("Category.not.found"));
    }

    @Override
    public Set<Category> findAll() {
        return repository.findAll();
    }
}
