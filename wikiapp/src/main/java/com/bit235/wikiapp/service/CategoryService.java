package com.bit235.wikiapp.service;

import com.bit235.wikiapp.model.Category;
import com.bit235.wikiapp.repository.ArticleRepository;
import com.bit235.wikiapp.repository.CategoryRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

/**
 * Service layer for category operations.
 * Deletion is guarded so that a category still holding articles cannot be
 * removed, which keeps every article pointing at an existing category.
 */
@Service
public class CategoryService {

    private final CategoryRepository categoryRepository;
    private final ArticleRepository articleRepository;

    public CategoryService(CategoryRepository categoryRepository,
                           ArticleRepository articleRepository) {
        this.categoryRepository = categoryRepository;
        this.articleRepository = articleRepository;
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

    /** Number of articles currently filed under a category. */
    public int countArticles(Long categoryId) {
        return articleRepository.findByCategoryId(categoryId).size();
    }

    /**
     * Delete a category. A category that still contains articles is kept so
     * that no article is left pointing at a missing category.
     *
     * @throws IllegalStateException when the category still holds articles
     */
    public void deleteById(Long id) {
        if (!articleRepository.findByCategoryId(id).isEmpty()) {
            throw new IllegalStateException(
                    "This category still contains articles. Delete or move those articles first.");
        }
        categoryRepository.deleteById(id);
    }
}
