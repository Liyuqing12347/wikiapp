package com.bit235.wikiapp.model;

import java.time.LocalDateTime;

/**
 * Model class representing a Wiki article.
 * An article belongs to one category (stored as categoryId); the resolved
 * Category object is attached by the service layer so the templates can
 * display the category name directly.
 */
public class Article {

    private Long id;
    private String title;
    private String content;
    private LocalDateTime createTime;
    private Long categoryId;

    /** Transient link to the resolved category, not persisted by the repository. */
    private Category category;

    public Article() {}

    public Article(Long id, String title, String content, Long categoryId) {
        this.id = id;
        this.title = title;
        this.content = content;
        this.categoryId = categoryId;
        this.createTime = LocalDateTime.now();
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public String getContent() { return content; }
    public void setContent(String content) { this.content = content; }

    public LocalDateTime getCreateTime() { return createTime; }
    public void setCreateTime(LocalDateTime createTime) { this.createTime = createTime; }

    public Long getCategoryId() { return categoryId; }
    public void setCategoryId(Long categoryId) { this.categoryId = categoryId; }

    public Category getCategory() { return category; }
    public void setCategory(Category category) { this.category = category; }
}
