package org.example.springsecurityoauth.controller;

import lombok.RequiredArgsConstructor;
import org.example.springsecurityoauth.dto.UserProfileResponse;
import org.example.springsecurityoauth.entity.User;
import org.example.springsecurityoauth.mapper.UserMapper;
import org.example.springsecurityoauth.service.UserService;
import org.springframework.security.oauth2.client.authentication.OAuth2AuthenticationToken;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api")
public class UserController {
    private final UserService userService;
    private final UserMapper userMapper;

    @GetMapping("/me")
    public UserProfileResponse me(OAuth2AuthenticationToken authentication) {
        User user = userService.getCurrentUser(authentication);
        return userMapper.toProfile(user);
    }
}
