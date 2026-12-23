package com.bit235.wikiapp.service;

import com.bit235.wikiapp.model.Category;
import com.bit235.wikiapp.repository.CategoryRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

/**
 * Service layer for category operations.
 */
@Service
public class CategoryService {

    private final CategoryRepository categoryRepository;

    public CategoryService(CategoryRepository categoryRepository) {
        this.categoryRepository = categoryRepository;
    }

    public List<Category> listAll() {
        return categoryRepository.findAll();
    }

    public Optional<Category> getById(Long id) {
        return categoryRepository.findById(id);
    }

    /**
     * Create a category. The name must be non-blank and unique (case-insensitive).
     *
     * @throws IllegalArgumentException on blank name
     * @throws IllegalStateException    on duplicate name
     */
    public void create(String name) {
        String trimmed = name == null ? "" : name.trim();
        if (trimmed.isEmpty()) {
            throw new IllegalArgumentException("Category name must not be empty.");
        }
        if (categoryRepository.existsByName(trimmed)) {
            throw new IllegalStateException("Category already exists.");
        }
        categoryRepository.save(new Category(null, trimmed));
    }

    public void deleteById(Long id) {
        categoryRepository.deleteById(id);
    }
}
