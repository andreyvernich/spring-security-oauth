package org.example.springsecurityoauth.mapper;

import org.example.springsecurityoauth.dto.UserProfileResponse;
import org.example.springsecurityoauth.entity.AppUser;
import org.springframework.stereotype.Component;

@Component
public class UserMapper {

    public UserProfileResponse toProfile(AppUser user) {
        return UserProfileResponse.builder()
                .userId(user.getId())
                .provider(user.getProvider())
                .providerUserId(user.getProviderUserId())
                .name(user.getName())
                .email(user.getEmail())
                .role(user.getRole())
                .build();
    }
}

