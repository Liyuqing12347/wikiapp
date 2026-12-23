package com.bit235.wikiapp.repository;

import com.bit235.wikiapp.model.Admin;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

/**
 * Repository for Wiki accounts.
 * Uses an in-memory ArrayList (an allowed storage approach per the brief).
 * Seed records are created with BCrypt hashed passwords; the plain passwords
 * below are only used to produce the hash and are not stored.
 */
@Repository
public class AdminRepository {

    private final List<Admin> accounts = new ArrayList<>();
    private final PasswordEncoder passwordEncoder;
    private Long nextId = 1L;

    public AdminRepository(PasswordEncoder passwordEncoder) {
        this.passwordEncoder = passwordEncoder;
        // Built-in administrator account used to log in to the admin console.
        accounts.add(new Admin(nextId++, "admin", passwordEncoder.encode("123456"), "ADMIN"));
        // Regular reader account (public viewing only, no CRUD rights).
        accounts.add(new Admin(nextId++, "richard", passwordEncoder.encode("123456"), "USER"));
        // Required test record: username "1", password "1", stored as a hash
        // with the same approach as every other account.
        accounts.add(new Admin(nextId++, "1", passwordEncoder.encode("1"), "ADMIN"));
    }

    /** Return all registered accounts. */
    public List<Admin> findAll() {
        return new ArrayList<>(accounts);
    }

    /** Find an account by its username (case-sensitive). */
    public Optional<Admin> findByUsername(String username) {
        return accounts.stream()
                .filter(a -> a.getUsername().equals(username))
                .findFirst();
    }

    /** Find an account by its id. */
    public Optional<Admin> findById(Long id) {
        return accounts.stream()
                .filter(a -> a.getId().equals(id))
                .findFirst();
    }

    /** Check whether a username has already been registered. */
    public boolean existsByUsername(String username) {
        return accounts.stream().anyMatch(a -> a.getUsername().equals(username));
    }

    /** Insert a new account (id is assigned automatically). */
    public void save(Admin account) {
        if (account.getId() == null) {
            account.setId(nextId++);
        }
        accounts.add(account);
    }

    /** Remove an account by id; no-op when the id does not exist. */
    public void deleteById(Long id) {
        accounts.removeIf(a -> a.getId().equals(id));
    }
}
