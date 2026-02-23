package org.example.springsecurityoauth.oauth;

import lombok.RequiredArgsConstructor;
import org.example.springsecurityoauth.config.AppSecurityProperties;
import org.example.springsecurityoauth.entity.Role;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
@RequiredArgsConstructor
public class RoleResolver {

    private final AppSecurityProperties appSecurityProperties;

    public Role resolve(String email) {
        if (email == null) {
            return Role.USER;
        }

        List<String> adminEmails = appSecurityProperties.adminEmails();
        if (adminEmails == null || adminEmails.isEmpty()) {
            return Role.USER;
        }

        String normalizedEmail = email.toLowerCase();
        boolean isAdmin = adminEmails.stream()
                .map(String::toLowerCase)
                .anyMatch(normalizedEmail::equals);

        return isAdmin ? Role.ADMIN : Role.USER;
    }
}

