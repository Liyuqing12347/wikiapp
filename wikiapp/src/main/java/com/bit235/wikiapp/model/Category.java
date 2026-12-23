package com.bit235.wikiapp.model;

/**
 * Model class representing a Wiki category.
 * One category can contain many articles; each article belongs to exactly one category.
 */
public class Category {

    private Long id;
    private String name;

    public Category() {}

    public Category(Long id, String name) {
        this.id = id;
        this.name = name;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
}
