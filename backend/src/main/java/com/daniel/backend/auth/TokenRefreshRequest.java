package com.daniel.backend.auth;

import lombok.Data;

@Data
public class TokenRefreshRequest {
    private String refreshToken;
}
