package com.bit235.wikiapp;

import com.bit235.wikiapp.model.Category;
import com.bit235.wikiapp.repository.ArticleRepository;
import com.bit235.wikiapp.repository.CategoryRepository;
import com.bit235.wikiapp.service.CategoryService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for category handling: creating a category, rejecting a
 * duplicate or blank name, deleting an empty category, and refusing to delete
 * a category that still holds articles.
 */
class CategoryServiceTest {

    private CategoryService categoryService;

    @BeforeEach
    void setUp() {
        categoryService = new CategoryService(new CategoryRepository(), new ArticleRepository());
    }

    @Test
    void validCategoryIsSaved() {
        int before = categoryService.listAll().size();
        categoryService.create("Business");
        assertEquals(before + 1, categoryService.listAll().size(),
                "A valid category should be added.");
    }

    @Test
    void duplicateCategoryNameIsRejected() {
        assertThrows(IllegalStateException.class,
                () -> categoryService.create("Community"),
                "A category name that already exists must be rejected.");
    }

    @Test
    void blankCategoryNameIsRejected() {
        assertThrows(IllegalArgumentException.class,
                () -> categoryService.create("   "),
                "A blank category name must be rejected.");
    }

    @Test
    void emptyCategoryCanBeDeleted() {
        categoryService.create("Business");
        Category created = categoryService.listAll().stream()
                .filter(c -> c.getName().equals("Business"))
                .findFirst()
                .orElseThrow();

        categoryService.deleteById(created.getId());

        assertTrue(categoryService.getById(created.getId()).isEmpty(),
                "An empty category should be removed.");
    }

    @Test
    void categoryWithArticlesCannotBeDeleted() {
        Category community = categoryService.listAll().stream()
                .filter(c -> c.getName().equals("Community"))
                .findFirst()
                .orElseThrow();

        assertThrows(IllegalStateException.class,
                () -> categoryService.deleteById(community.getId()),
                "A category that still holds articles must not be deleted.");
        assertTrue(categoryService.getById(community.getId()).isPresent(),
                "The protected category should still exist.");
    }
}
