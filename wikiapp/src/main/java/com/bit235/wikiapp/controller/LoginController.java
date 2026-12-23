package com.bit235.wikiapp.controller;

import com.bit235.wikiapp.model.Admin;
import com.bit235.wikiapp.service.AuthService;
import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

/**
 * Handles the public entry points: login, logout and self-registration.
 * Login details are checked by the AuthService against the stored password hash.
 */
@Controller
public class LoginController {

    private final AuthService authService;

    public LoginController(AuthService authService) {
        this.authService = authService;
    }

    /** Root URL sends the visitor to the home page. */
    @GetMapping("/")
    public String index() {
        return "redirect:/home";
    }

    @GetMapping("/login")
    public String loginPage() {
        return "login";
    }

    @GetMapping("/login-error")
    public String loginErrorPage() {
        return "login-error";
    }

    /** Public registration page: creates a regular reader (USER) account. */
    @GetMapping("/register")
    public String registerPage() {
        return "register";
    }

    @PostMapping("/register")
    public String register(@RequestParam String username,
                           @RequestParam String password,
                           @RequestParam String confirmPassword,
                           Model model) {
        // Client-side JS checks the same rule; repeat it on the server as a safeguard.
        if (password == null || !password.equals(confirmPassword)) {
            model.addAttribute("error", "Passwords do not match.");
            return "register";
        }
        try {
            authService.register(username, password, "USER");
            return "redirect:/login";
        } catch (RuntimeException e) {
            model.addAttribute("error", e.getMessage());
            return "register";
        }
    }

    /**
     * Process the login form. On success the account identity and role are
     * stored in the session so the admin stays logged in while navigating.
     */
    @PostMapping("/doLogin")
    public String doLogin(@RequestParam String username,
                          @RequestParam String password,
                          HttpSession session) {
        Admin account = authService.login(username, password);
        if (account != null) {
            session.setAttribute("loginId", account.getId());
            session.setAttribute("loginUser", account.getUsername());
            session.setAttribute("loginRole", account.getRole());
            return "redirect:/home";
        }
        return "redirect:/login-error";
    }

    /** Log out: invalidate the session and return to the login page. */
    @GetMapping("/logout")
    public String logout(HttpSession session) {
        session.invalidate();
        return "redirect:/login";
    }
}
