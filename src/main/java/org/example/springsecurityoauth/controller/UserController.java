package org.example.springsecurityoauth.controller;

import lombok.RequiredArgsConstructor;
import org.example.springsecurityoauth.dto.UserProfileResponse;
import org.example.springsecurityoauth.entity.AppUser;
import org.example.springsecurityoauth.mapper.UserMapper;
import org.example.springsecurityoauth.service.AppUserService;
import org.springframework.security.oauth2.client.authentication.OAuth2AuthenticationToken;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api")
public class UserController {
    private final AppUserService appUserService;
    private final UserMapper userMapper;

    @GetMapping("/me")
    public UserProfileResponse me(OAuth2AuthenticationToken authentication) {
        AppUser user = appUserService.getCurrentUser(authentication);
        return userMapper.toProfile(user);
    }
}
