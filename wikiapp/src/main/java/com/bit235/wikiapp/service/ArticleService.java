package com.bit235.wikiapp.service;

import com.bit235.wikiapp.model.Article;
import com.bit235.wikiapp.model.Category;
import com.bit235.wikiapp.repository.ArticleRepository;
import com.bit235.wikiapp.repository.CategoryRepository;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

/**
 * Service layer for article operations (the CRUD workflow of the wiki).
 * It coordinates the ArticleRepository and CategoryRepository so that
 * every returned article carries its resolved category object.
 */
@Service
public class ArticleService {

    private final ArticleRepository articleRepository;
    private final CategoryRepository categoryRepository;

    public ArticleService(ArticleRepository articleRepository,
                          CategoryRepository categoryRepository) {
        this.articleRepository = articleRepository;
        this.categoryRepository = categoryRepository;
    }

    /** All articles, newest seed order, each attached with its category. */
    public List<Article> listAll() {
        List<Article> result = new ArrayList<>();
        for (Article article : articleRepository.findAll()) {
            result.add(attachCategory(article));
        }
        return result;
    }

    /** Articles belonging to one category. */
    public List<Article> listByCategoryId(Long categoryId) {
        List<Article> result = new ArrayList<>();
        for (Article article : articleRepository.findByCategoryId(categoryId)) {
            result.add(attachCategory(article));
        }
        return result;
    }

    public Article getById(Long id) {
        Optional<Article> article = articleRepository.findById(id);
        return article.map(this::attachCategory).orElse(null);
    }

    /**
     * Create a new article. Basic server-side validation mirrors the
     * HTML/JavaScript checks performed in the browser.
     *
     * @throws IllegalArgumentException when title, content or category is missing
     */
    public void create(String title, String content, Long categoryId) {
        validate(title, content, categoryId);
        Article article = new Article(null, title.trim(), content.trim(), categoryId);
        articleRepository.save(article);
    }

    /** Update an existing article matched by id. */
    public void update(Long id, String title, String content, Long categoryId) {
        validate(title, content, categoryId);
        Article existing = articleRepository.findById(id).orElse(null);
        if (existing == null) {
            throw new IllegalArgumentException("Article not found.");
        }
        existing.setTitle(title.trim());
        existing.setContent(content.trim());
        existing.setCategoryId(categoryId);
        articleRepository.update(existing);
    }

    public void deleteById(Long id) {
        articleRepository.deleteById(id);
    }

    /** Attach the resolved Category to an article for the views. */
    private Article attachCategory(Article article) {
        categoryRepository.findById(article.getCategoryId())
                .ifPresent(article::setCategory);
        return article;
    }

    private void validate(String title, String content, Long categoryId) {
        if (title == null || title.isBlank()) {
            throw new IllegalArgumentException("Article title must not be empty.");
        }
        if (content == null || content.isBlank()) {
            throw new IllegalArgumentException("Article content must not be empty.");
        }
        if (categoryId == null) {
            throw new IllegalArgumentException("Please choose a category.");
        }
    }
}
