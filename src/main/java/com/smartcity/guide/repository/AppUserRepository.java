package com.smartcity.guide.repository;

import com.smartcity.guide.model.AppUser;
import java.util.Optional;
import org.springframework.lang.NonNull;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AppUserRepository extends JpaRepository<AppUser, Long> {
    Optional<AppUser> findByUsername(@NonNull String username);

    boolean existsByUsername(@NonNull String username);

    boolean existsByEmail(@NonNull String email);
}
