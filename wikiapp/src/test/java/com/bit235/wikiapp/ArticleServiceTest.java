package com.bit235.wikiapp;

import com.bit235.wikiapp.repository.ArticleRepository;
import com.bit235.wikiapp.repository.CategoryRepository;
import com.bit235.wikiapp.service.ArticleService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for article creation and input validation: a valid article
 * is saved, while blank title or content is rejected.
 */
class ArticleServiceTest {

    private ArticleService articleService;

    @BeforeEach
    void setUp() {
        articleService = new ArticleService(new ArticleRepository(), new CategoryRepository());
    }

    @Test
    void validArticleIsSaved() {
        int before = articleService.listAll().size();
        articleService.create("Test Article", "This is some test content.", 1L);
        assertEquals(before + 1, articleService.listAll().size(),
                "A valid article should be added to the repository.");
    }

    @Test
    void blankTitleIsRejected() {
        assertThrows(IllegalArgumentException.class,
                () -> articleService.create("   ", "Content without a title.", 1L),
                "An article with a blank title must be rejected.");
    }

    @Test
    void blankContentIsRejected() {
        assertThrows(IllegalArgumentException.class,
                () -> articleService.create("Title without content", "  ", 1L),
                "An article with blank content must be rejected.");
    }
}
