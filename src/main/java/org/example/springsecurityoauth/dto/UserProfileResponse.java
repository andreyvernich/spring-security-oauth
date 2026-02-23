package org.example.springsecurityoauth.dto;

import lombok.Builder;
import org.example.springsecurityoauth.entity.AuthProvider;
import org.example.springsecurityoauth.entity.Role;

import java.util.UUID;

@Builder
public record UserProfileResponse(
        UUID userId,
        AuthProvider provider,
        String providerUserId,
        String name,
        String email,
        Role role
) {

}
