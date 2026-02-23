package org.example.springsecurityoauth.dto;

import lombok.Builder;

@Builder
public record AdminPingResponse (
    String status,
    String scope
) {

    }

