package com.bit235.wikiapp.service;

import com.bit235.wikiapp.model.Admin;
import com.bit235.wikiapp.repository.AdminRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

/**
 * Service layer responsible for authentication and account management.
 * It talks to the AdminRepository and uses the PasswordEncoder to hash
 * passwords and verify login attempts. Controllers call this service;
 * they do not talk to the repository directly.
 */
@Service
public class AuthService {

    private final AdminRepository adminRepository;
    private final PasswordEncoder passwordEncoder;

    public AuthService(AdminRepository adminRepository, PasswordEncoder passwordEncoder) {
        this.adminRepository = adminRepository;
        this.passwordEncoder = passwordEncoder;
    }

    /**
     * Check a login attempt. The submitted plain password is matched against
     * the stored BCrypt hash; the plain password is never compared directly.
     *
     * @return the logged-in account, or null when the credentials are wrong.
     */
    public Admin login(String username, String rawPassword) {
        if (username == null || rawPassword == null) {
            return null;
        }
        Optional<Admin> account = adminRepository.findByUsername(username.trim());
        if (account.isPresent()
                && passwordEncoder.matches(rawPassword, account.get().getPasswordHash())) {
            return account.get();
        }
        return null;
    }

    /**
     * Register a new account. The password is hashed before it is stored.
     *
     * @throws IllegalArgumentException if the username or password is blank
     * @throws IllegalStateException    if the username already exists
     */
    public Admin register(String username, String rawPassword, String role) {
        String name = username == null ? "" : username.trim();
        if (name.isEmpty() || rawPassword == null || rawPassword.isBlank()) {
            throw new IllegalArgumentException("Username and password must not be empty.");
        }
        if (adminRepository.existsByUsername(name)) {
            throw new IllegalStateException("Username already exists, please choose another one.");
        }
        Admin account = new Admin(null, name, passwordEncoder.encode(rawPassword), role);
        adminRepository.save(account);
        return account;
    }

    public List<Admin> listAccounts() {
        return adminRepository.findAll();
    }

    public Optional<Admin> findById(Long id) {
        return adminRepository.findById(id);
    }

    public void deleteById(Long id) {
        adminRepository.deleteById(id);
    }
}
