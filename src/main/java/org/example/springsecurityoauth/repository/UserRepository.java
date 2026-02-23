package org.example.springsecurityoauth.repository;

import org.example.springsecurityoauth.entity.User;
import org.example.springsecurityoauth.entity.AuthProvider;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import java.util.UUID;

@Repository
public interface UserRepository extends JpaRepository<User, UUID> {
    Optional<User> findByProviderAndProviderUserId(AuthProvider authProvider, String providerUserId);
}
