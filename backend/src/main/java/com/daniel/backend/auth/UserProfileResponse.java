package com.daniel.backend.auth;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
class UserProfileResponse {
    private String username;
    private String email;
    private boolean verified;
}
