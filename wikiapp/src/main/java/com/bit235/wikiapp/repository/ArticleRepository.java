package com.bit235.wikiapp.repository;

import com.bit235.wikiapp.model.Article;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

/**
 * Repository for Wiki articles, backed by an in-memory ArrayList.
 * Seed articles give the public pages realistic content to display.
 */
@Repository
public class ArticleRepository {

    private final List<Article> articles = new ArrayList<>();
    private Long nextId = 1L;

    public ArticleRepository() {
        articles.add(new Article(nextId++, "Welcome to the community",
                "This wiki is a shared place for useful notes, guides, and ideas. "
                        + "Browse the categories or open an article to learn more.", 1L));
        articles.add(new Article(nextId++, "Getting started with Java",
                "Java is a general-purpose programming language built around readable code "
                        + "and a virtual machine that runs on many different platforms.", 2L));
        articles.add(new Article(nextId++, "A brief history of the web",
                "The World Wide Web began as a way to share information between researchers. "
                        + "Today it connects people, ideas, and services around the globe.", 3L));
        articles.add(new Article(nextId++, "Machine Learning",
                "Machine Learning (ML) is a subset of artificial intelligence that enables "
                        + "systems to learn patterns from data and make predictions or decisions. "
                        + "It covers data collection, feature engineering, model training and "
                        + "model evaluation to create predictive models.", 3L));
    }

    public List<Article> findAll() {
        return new ArrayList<>(articles);
    }

    public List<Article> findByCategoryId(Long categoryId) {
        return articles.stream()
                .filter(a -> a.getCategoryId().equals(categoryId))
                .toList();
    }

    public Optional<Article> findById(Long id) {
        return articles.stream()
                .filter(a -> a.getId().equals(id))
                .findFirst();
    }

    public void save(Article article) {
        if (article.getId() == null) {
            article.setId(nextId++);
        }
        articles.add(article);
    }

    /** Update an existing article in place (matched by id). */
    public void update(Article article) {
        for (int i = 0; i < articles.size(); i++) {
            if (articles.get(i).getId().equals(article.getId())) {
                articles.set(i, article);
                return;
            }
        }
    }

    public void deleteById(Long id) {
        articles.removeIf(a -> a.getId().equals(id));
    }
}
