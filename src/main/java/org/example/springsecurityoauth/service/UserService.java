package org.example.springsecurityoauth.service;

import lombok.RequiredArgsConstructor;
import org.example.springsecurityoauth.entity.User;
import org.example.springsecurityoauth.entity.AuthProvider;
import org.example.springsecurityoauth.repository.UserRepository;
import org.springframework.security.oauth2.client.authentication.OAuth2AuthenticationToken;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository userRepository;

    @Transactional(readOnly = true)
    public User getCurrentUser(OAuth2AuthenticationToken authentication) {
        String providerUserId = authentication.getName();

        return userRepository.findByProviderAndProviderUserId(AuthProvider.GOOGLE, providerUserId)
                .orElseThrow(() -> new IllegalStateException("Authenticated user not found"));
    }
}