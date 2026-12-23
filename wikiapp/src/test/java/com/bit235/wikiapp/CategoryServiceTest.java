package com.bit235.wikiapp;

import com.bit235.wikiapp.repository.CategoryRepository;
import com.bit235.wikiapp.service.CategoryService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for category creation: a new category is saved, and a
 * duplicate (case-insensitive) name is rejected.
 */
class CategoryServiceTest {

    private CategoryService categoryService;

    @BeforeEach
    void setUp() {
        categoryService = new CategoryService(new CategoryRepository());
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
}
