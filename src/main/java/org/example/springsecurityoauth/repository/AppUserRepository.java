package org.example.springsecurityoauth.repository;

import org.example.springsecurityoauth.entity.AppUser;
import org.example.springsecurityoauth.entity.AuthProvider;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import java.util.UUID;

@Repository
public interface AppUserRepository extends JpaRepository<AppUser, UUID> {
    Optional<AppUser> findByProviderAndProviderUserId(AuthProvider authProvider, String providerUserId);
}
