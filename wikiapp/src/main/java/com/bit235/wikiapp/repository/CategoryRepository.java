package com.bit235.wikiapp.repository;

import com.bit235.wikiapp.model.Category;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

/**
 * Repository for Wiki categories, backed by an in-memory ArrayList.
 */
@Repository
public class CategoryRepository {

    private final List<Category> categories = new ArrayList<>();
    private Long nextId = 1L;

    public CategoryRepository() {
        categories.add(new Category(nextId++, "Community"));
        categories.add(new Category(nextId++, "Programming"));
        categories.add(new Category(nextId++, "Technology"));
    }

    public List<Category> findAll() {
        return new ArrayList<>(categories);
    }

    public Optional<Category> findById(Long id) {
        return categories.stream()
                .filter(c -> c.getId().equals(id))
                .findFirst();
    }

    public boolean existsByName(String name) {
        return categories.stream()
                .anyMatch(c -> c.getName().equalsIgnoreCase(name == null ? "" : name.trim()));
    }

    public void save(Category category) {
        if (category.getId() == null) {
            category.setId(nextId++);
        }
        categories.add(category);
    }

    public void deleteById(Long id) {
        categories.removeIf(c -> c.getId().equals(id));
    }
}
