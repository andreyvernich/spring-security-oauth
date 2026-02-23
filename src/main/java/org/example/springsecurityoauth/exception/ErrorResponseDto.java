package org.example.springsecurityoauth.exception;

import lombok.Builder;

import java.time.Instant;

@Builder
public record ErrorResponseDto(
        String message,
        int status,
        String path,
        Instant timestamp
) {
}
