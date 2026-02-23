package org.example.springsecurityoauth.oauth;

public record OAuth2UserAttributes(
        String providerUserId,
        String name,
        String email
) {
}
