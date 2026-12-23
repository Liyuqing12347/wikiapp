package com.bit235.wikiapp.model;

/**
 * Model class representing an account that can log in to the Wiki application.
 * A record can either be an administrator (role "ADMIN") who can manage
 * articles, categories and accounts, or a regular reader (role "USER").
 * The password is always stored as a BCrypt hash — the plain password is
 * never kept in memory or persisted.
 */
public class Admin {

    private Long id;
    private String username;
    private String passwordHash;
    private String role;

    public Admin() {}

    public Admin(Long id, String username, String passwordHash, String role) {
        this.id = id;
        this.username = username;
        this.passwordHash = passwordHash;
        this.role = role;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getUsername() { return username; }
    public void setUsername(String username) { this.username = username; }

    public String getPasswordHash() { return passwordHash; }
    public void setPasswordHash(String passwordHash) { this.passwordHash = passwordHash; }

    public String getRole() { return role; }
    public void setRole(String role) { this.role = role; }

    /** Convenience flag used by the views to decide whether admin links are shown. */
    public boolean isAdmin() {
        return "ADMIN".equals(role);
    }
}
