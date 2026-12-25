package com.daniel.backend.auth;

import lombok.Data;

@Data
public class DeleteAccountRequest {
    private String email;
    private String password;
}
