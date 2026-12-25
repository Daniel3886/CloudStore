package com.daniel.backend.auth;

import lombok.Data;

@Data
class ChangePasswordRequest {
    private String email;
    private String currentPassword;
    private String newPassword;
}
