package com.bit235.wikiapp;

import com.bit235.wikiapp.model.Admin;
import com.bit235.wikiapp.repository.AdminRepository;
import com.bit235.wikiapp.service.AuthService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for authentication logic: successful and failed login,
 * password hashing (plain text must never be stored) and duplicate
 * username registration.
 */
class AuthServiceTest {

    private AuthService authService;
    private AdminRepository adminRepository;
    private final PasswordEncoder encoder = new BCryptPasswordEncoder();

    @BeforeEach
    void setUp() {
        adminRepository = new AdminRepository(encoder);
        authService = new AuthService(adminRepository, encoder);
    }

    @Test
    void loginWithCorrectPasswordSucceeds() {
        Admin account = authService.login("admin", "123456");
        assertNotNull(account, "Seeded admin should log in with the correct password.");
        assertEquals("ADMIN", account.getRole());
    }

    @Test
    void loginWithWrongPasswordFails() {
        assertNull(authService.login("admin", "wrong-password"),
                "Login must fail when the password is incorrect.");
    }

    @Test
    void passwordIsStoredAsHashNotPlainText() {
        Admin admin = adminRepository.findByUsername("admin").orElseThrow();
        assertNotEquals("123456", admin.getPasswordHash(),
                "Stored password must not be the plain text.");
        assertTrue(admin.getPasswordHash().startsWith("$2"),
                "Stored password should be a BCrypt hash.");
    }

    @Test
    void requiredTestRecordOneAndOneCanLogIn() {
        // Required by the brief: account username "1", password "1", hashed the same way.
        Admin testAccount = authService.login("1", "1");
        assertNotNull(testAccount, "The required test account (1 / 1) should log in.");
    }

    @Test
    void registerDuplicateUsernameIsRejected() {
        assertThrows(IllegalStateException.class,
                () -> authService.register("admin", "new-pass", "ADMIN"),
                "A username that already exists must not be registered twice.");
    }
}
