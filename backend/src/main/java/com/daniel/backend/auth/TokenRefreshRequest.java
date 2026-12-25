package com.daniel.backend.auth;

import lombok.Data;

@Data
class TokenRefreshRequest {
    private String refreshToken;
}
