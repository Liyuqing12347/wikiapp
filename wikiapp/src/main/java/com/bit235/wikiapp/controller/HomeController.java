package com.bit235.wikiapp.controller;

import com.bit235.wikiapp.model.Article;
import com.bit235.wikiapp.model.Category;
import com.bit235.wikiapp.service.ArticleService;
import com.bit235.wikiapp.service.CategoryService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

/**
 * Public-facing pages: home page with recent articles, the article library,
 * the category list and a single category / single article view.
 * These pages can be viewed without logging in; editing is restricted to admins.
 */
@Controller
public class HomeController {

    private final ArticleService articleService;
    private final CategoryService categoryService;

    public HomeController(ArticleService articleService, CategoryService categoryService) {
        this.articleService = articleService;
        this.categoryService = categoryService;
    }

    /** Home page: shows a preview of the most recent articles. */
    @GetMapping("/home")
    public String home(Model model) {
        model.addAttribute("articles", articleService.listAll());
        model.addAttribute("categories", categoryService.listAll());
        return "home";
    }

    /** All articles, optionally filtered by a category id. */
    @GetMapping("/articles")
    public String articles(@RequestParam(required = false) Long category, Model model) {
        List<Article> articles = (category == null)
                ? articleService.listAll()
                : articleService.listByCategoryId(category);
        model.addAttribute("articles", articles);
        model.addAttribute("categories", categoryService.listAll());
        model.addAttribute("activeCategory", category);
        return "articles/list";
    }

    /** Single article detail page; its category name links to that category. */
    @GetMapping("/articles/{id}")
    public String articleDetail(@PathVariable Long id, Model model) {
        Article article = articleService.getById(id);
        if (article == null) {
            return "redirect:/articles";
        }
        model.addAttribute("article", article);
        return "articles/detail";
    }

    /** Category list page. */
    @GetMapping("/categories")
    public String categories(Model model) {
        model.addAttribute("categories", categoryService.listAll());
        return "categories/list";
    }

    /** All articles that belong to one category. */
    @GetMapping("/categories/{id}")
    public String categoryDetail(@PathVariable Long id, Model model) {
        Category category = categoryService.getById(id).orElse(null);
        if (category == null) {
            return "redirect:/categories";
        }
        model.addAttribute("category", category);
        model.addAttribute("articles", articleService.listByCategoryId(id));
        return "categories/detail";
    }
}
