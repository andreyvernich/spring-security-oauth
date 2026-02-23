package org.example.springsecurityoauth.dto;

import lombok.Builder;

import java.time.Instant;

@Builder
public record ApiMessageResponse(
        String message,
        Instant timestamp,
        String path
) {

}