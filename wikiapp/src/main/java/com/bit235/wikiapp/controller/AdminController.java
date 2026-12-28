package com.bit235.wikiapp.controller;

import com.bit235.wikiapp.model.Admin;
import com.bit235.wikiapp.model.Article;
import com.bit235.wikiapp.model.Category;
import com.bit235.wikiapp.service.ArticleService;
import com.bit235.wikiapp.service.AuthService;
import com.bit235.wikiapp.service.CategoryService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

/**
 * Admin console controller. Every route under /admin is protected by the
 * AdminAuthInterceptor (session check). This controller provides the full
 * CRUD workflow for articles and categories, plus account management.
 */
@Controller
@RequestMapping("/admin")
public class AdminController {

    private final ArticleService articleService;
    private final CategoryService categoryService;
    private final AuthService authService;

    public AdminController(ArticleService articleService,
                           CategoryService categoryService,
                           AuthService authService) {
        this.articleService = articleService;
        this.categoryService = categoryService;
        this.authService = authService;
    }

    // ---------------------------------------------------------------------
    // Article management
    // ---------------------------------------------------------------------

    /** Admin console home: shows all existing articles with Edit / Delete. */
    @GetMapping
    public String manageArticles(Model model) {
        model.addAttribute("articles", articleService.listAll());
        return "admin/articles";
    }

    /** Form for creating a new article. */
    @GetMapping("/articles/new")
    public String createArticleForm(Model model) {
        model.addAttribute("article", new Article());
        model.addAttribute("categories", categoryService.listAll());
        return "admin/article-form";
    }

    /** Save a new article submitted from the create form. */
    @PostMapping("/articles")
    public String createArticle(@RequestParam String title,
                                @RequestParam String content,
                                @RequestParam Long categoryId,
                                Model model) {
        try {
            articleService.create(title, content, categoryId);
            return "redirect:/admin";
        } catch (RuntimeException e) {
            model.addAttribute("error", e.getMessage());
            model.addAttribute("categories", categoryService.listAll());
            return "admin/article-form";
        }
    }

    /** Form for editing an existing article. */
    @GetMapping("/articles/{id}/edit")
    public String editArticleForm(@PathVariable Long id, Model model) {
        Article article = articleService.getById(id);
        if (article == null) {
            return "redirect:/admin";
        }
        model.addAttribute("article", article);
        model.addAttribute("categories", categoryService.listAll());
        return "admin/article-form";
    }

    /** Save the updates made to an article. */
    @PostMapping("/articles/{id}")
    public String updateArticle(@PathVariable Long id,
                                @RequestParam String title,
                                @RequestParam String content,
                                @RequestParam Long categoryId,
                                Model model) {
        try {
            articleService.update(id, title, content, categoryId);
            return "redirect:/admin";
        } catch (RuntimeException e) {
            model.addAttribute("error", e.getMessage());
            model.addAttribute("categories", categoryService.listAll());
            return "admin/article-form";
        }
    }

    /** Delete-articles page: lists every article with a Delete button. */
    @GetMapping("/articles/delete")
    public String deleteArticlesPage(Model model) {
        model.addAttribute("articles", articleService.listAll());
        return "admin/articles-delete";
    }

    /** Confirmation page before an article is removed. */
    @GetMapping("/articles/{id}/delete")
    public String confirmDeleteArticle(@PathVariable Long id, Model model) {
        Article article = articleService.getById(id);
        if (article == null) {
            return "redirect:/admin/articles/delete";
        }
        model.addAttribute("article", article);
        return "admin/article-delete-confirm";
    }

    /** Perform the article deletion after confirmation. */
    @PostMapping("/articles/{id}/delete")
    public String deleteArticle(@PathVariable Long id) {
        articleService.deleteById(id);
        return "redirect:/admin/articles/delete";
    }

    // ---------------------------------------------------------------------
    // Category management
    // ---------------------------------------------------------------------

    /** Form for creating a new category. */
    @GetMapping("/categories/new")
    public String createCategoryForm() {
        return "admin/category-form";
    }

    /** Save a new category submitted from the create form. */
    @PostMapping("/categories")
    public String createCategory(@RequestParam String name, Model model) {
        try {
            categoryService.create(name);
            return "redirect:/admin";
        } catch (RuntimeException e) {
            model.addAttribute("error", e.getMessage());
            return "admin/category-form";
        }
    }

    /** Delete-categories page: lists every category with a Delete button. */
    @GetMapping("/categories/delete")
    public String deleteCategoriesPage(Model model) {
        List<Category> categories = categoryService.listAll();
        Map<Long, Integer> articleCounts = new LinkedHashMap<>();
        for (Category category : categories) {
            articleCounts.put(category.getId(), categoryService.countArticles(category.getId()));
        }
        model.addAttribute("categories", categories);
        model.addAttribute("articleCounts", articleCounts);
        return "admin/categories-delete";
    }

    /** Confirmation page before a category is removed. */
    @GetMapping("/categories/{id}/delete")
    public String confirmDeleteCategory(@PathVariable Long id, Model model) {
        Optional<Category> category = categoryService.getById(id);
        if (category.isEmpty()) {
            return "redirect:/admin/categories/delete";
        }
        model.addAttribute("category", category.get());
        model.addAttribute("articleCount", categoryService.countArticles(id));
        return "admin/category-delete-confirm";
    }

    /** Perform the category deletion after confirmation. */
    @PostMapping("/categories/{id}/delete")
    public String deleteCategory(@PathVariable Long id, Model model) {
        try {
            categoryService.deleteById(id);
            return "redirect:/admin/categories/delete";
        } catch (IllegalStateException e) {
            Optional<Category> category = categoryService.getById(id);
            model.addAttribute("category", category.orElse(null));
            model.addAttribute("articleCount", categoryService.countArticles(id));
            model.addAttribute("error", e.getMessage());
            return "admin/category-delete-confirm";
        }
    }

    // ---------------------------------------------------------------------
    // Account management
    // ---------------------------------------------------------------------

    /** Manage accounts: list all registered administrators and readers. */
    @GetMapping("/users")
    public String manageAccounts(Model model) {
        model.addAttribute("accounts", authService.listAccounts());
        return "admin/users";
    }

    /** Form for adding a new administrator account. */
    @GetMapping("/register")
    public String addAdminForm() {
        return "admin/admin-form";
    }

    /** Add a new administrator account (password is hashed by the service). */
    @PostMapping("/register")
    public String addAdmin(@RequestParam String username,
                           @RequestParam String password,
                           @RequestParam String confirmPassword,
                           Model model) {
        if (password == null || !password.equals(confirmPassword)) {
            model.addAttribute("error", "Passwords do not match.");
            return "admin/admin-form";
        }
        try {
            authService.register(username, password, "ADMIN");
            return "redirect:/admin/users";
        } catch (RuntimeException e) {
            model.addAttribute("error", e.getMessage());
            return "admin/admin-form";
        }
    }

    /** Confirmation page before an account is removed. */
    @GetMapping("/users/{id}/delete")
    public String confirmDeleteAccount(@PathVariable Long id, Model model) {
        Optional<Admin> account = authService.findById(id);
        if (account.isEmpty()) {
            return "redirect:/admin/users";
        }
        model.addAttribute("account", account.get());
        return "admin/admin-delete-confirm";
    }

    /** Perform the account deletion after confirmation. */
    @PostMapping("/users/{id}/delete")
    public String deleteAccount(@PathVariable Long id) {
        authService.deleteById(id);
        return "redirect:/admin/users";
    }
}
