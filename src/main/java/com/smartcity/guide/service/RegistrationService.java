package com.smartcity.guide.service;

import com.smartcity.guide.model.AppUser;
import com.smartcity.guide.repository.AppUserRepository;
import java.util.Locale;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class RegistrationService {
    private final AppUserRepository users;
    private final PasswordEncoder passwordEncoder;

    public RegistrationService(AppUserRepository users, PasswordEncoder passwordEncoder) {
        this.users = users;
        this.passwordEncoder = passwordEncoder;
    }

    @Transactional
    @SuppressWarnings("null")
    public void register(String username, String email, String password) {
        String normalizedUsername = username.trim();
        String normalizedEmail = email.trim().toLowerCase(Locale.ROOT);
        if (users.existsByUsername(normalizedUsername)) {
            throw new IllegalArgumentException("That username is already registered.");
        }
        if (users.existsByEmail(normalizedEmail)) {
            throw new IllegalArgumentException("That email address is already registered.");
        }
        users.save(new AppUser(normalizedUsername, normalizedEmail, passwordEncoder.encode(password)));
    }
}
