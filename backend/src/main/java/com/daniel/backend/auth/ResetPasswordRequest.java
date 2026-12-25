package com.daniel.backend.auth;

import lombok.Data;

@Data
public class ResetPasswordRequest {
    private String email;
    private String password;
}
