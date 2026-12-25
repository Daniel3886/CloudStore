package com.daniel.backend.auth;

import lombok.Data;

@Data
public class ResendCodeRequest {
    private String email;
}
