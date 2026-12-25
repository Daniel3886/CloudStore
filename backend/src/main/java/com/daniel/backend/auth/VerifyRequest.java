package com.daniel.backend.auth;

import lombok.Data;

@Data
public class VerifyRequest {
    private String email;
    private String verificationCode;
}
