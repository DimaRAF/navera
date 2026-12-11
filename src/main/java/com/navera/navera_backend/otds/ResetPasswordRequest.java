package com.navera.navera_backend.otds;

import jakarta.validation.constraints.NotNull;

public record ResetPasswordRequest(
        @NotNull(message = "Token is required")
        String token,
        @NotNull(message = "New Password is required")
        String newPassword
) {
}
