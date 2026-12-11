package com.navera.navera_backend.otds;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record LoginRequest(
        @NotNull(message = "username is required")
        @Size(min = 2, max = 50, message = "min 2 char and max 50 char")
        String username,
        @NotNull(message = "password is required")
        @Size(min = 2, max = 50, message = "min 2 char and max 50 char")
        String password

) {

}
