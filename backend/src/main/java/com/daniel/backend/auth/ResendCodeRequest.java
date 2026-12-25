package com.daniel.backend.auth;

import lombok.Data;

@Data
class ResendCodeRequest {
    private String email;
}
