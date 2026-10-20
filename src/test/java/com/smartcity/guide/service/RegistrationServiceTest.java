package com.smartcity.guide.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import com.smartcity.guide.model.AppUser;
import com.smartcity.guide.repository.AppUserRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.security.crypto.password.PasswordEncoder;

@ExtendWith(MockitoExtension.class)
@SuppressWarnings("null")
class RegistrationServiceTest {
    @Mock
    private AppUserRepository users;

    @Mock
    private PasswordEncoder passwordEncoder;

    @InjectMocks
    private RegistrationService registrationService;

    @Test
    void registerNormalizesAccountDetailsAndEncodesPassword() {
        when(passwordEncoder.encode("secure-password")).thenReturn("encoded-password");

        registrationService.register("  cityfan  ", "  CITYFAN@example.com ", "secure-password");

        ArgumentCaptor<AppUser> userCaptor = ArgumentCaptor.forClass(AppUser.class);
        verify(users).save(userCaptor.capture());
        assertEquals("cityfan", userCaptor.getValue().getUsername());
        assertEquals("cityfan@example.com", userCaptor.getValue().getEmail());
        assertEquals("encoded-password", userCaptor.getValue().getPassword());
        assertEquals("ROLE_USER", userCaptor.getValue().getRole());
    }

    @Test
    void registerRejectsAnExistingUsername() {
        when(users.existsByUsername("cityfan")).thenReturn(true);

        assertThrows(IllegalArgumentException.class,
                () -> registrationService.register("cityfan", "cityfan@example.com", "secure-password"));

        verify(users, never()).save(any(AppUser.class));
    }

    @Test
    void registerRejectsAnExistingEmail() {
        when(users.existsByEmail("cityfan@example.com")).thenReturn(true);

        assertThrows(IllegalArgumentException.class,
                () -> registrationService.register("cityfan", "cityfan@example.com", "secure-password"));

        verify(users, never()).save(any(AppUser.class));
    }
}
