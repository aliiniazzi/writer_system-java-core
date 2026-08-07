package net.daneshkar.writer_system.service.impl;

import net.daneshkar.writer_system.entity.Category;
import net.daneshkar.writer_system.exeption.BusinessException;
import net.daneshkar.writer_system.repository.CategoryRepository;
import net.daneshkar.writer_system.service.CategoryService;

import java.util.List;

public class CategoryServiceImpl implements CategoryService {

    private final CategoryRepository repository;

    public CategoryServiceImpl(CategoryRepository repository) {
        this.repository = repository;
    }

    @Override
    public Category addCategory(Category category) {
        return repository.save(category);
    }

    @Override
    public Category findById(Long categoryId)
            throws BusinessException {

        return repository.findById(categoryId)
                .orElseThrow(() ->
                        new BusinessException(
                                "Category.not.found"
                        )
                );
    }

    @Override
    public List<Category> findAll() {
        return repository.findAll();
    }
}