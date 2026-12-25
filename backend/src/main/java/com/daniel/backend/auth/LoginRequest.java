package com.daniel.backend.auth;

import lombok.Data;

@Data
class LoginRequest {
    private String email;
    private String password;
}
