package com.daniel.backend.auth;

import lombok.Data;

@Data
class DeleteAccountRequest {
    private String email;
    private String password;
}
