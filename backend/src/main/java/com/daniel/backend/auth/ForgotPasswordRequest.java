package com.daniel.backend.auth;

import lombok.Data;

@Data
class ForgotPasswordRequest {
    private String email;
}
