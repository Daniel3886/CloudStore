package com.daniel.backend.auth;

import lombok.Data;

@Data
class ResetPasswordRequest {
    private String email;
    private String password;
}
