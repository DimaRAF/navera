package com.navera.navera_backend.otds;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record SignupRequest(
        @NotNull(message = "username is required")
        @Size(min = 2, max = 50, message = "min 2 char and max 50 char")
        String username,
        @NotNull(message = "password is required")
        @Size(min = 2, max = 50, message = "min 2 char and max 50 char")
        String password,
        @NotNull(message = "First Name is required")
        @Size(min = 2, max = 50, message = "min 2 char and max 50 char")
        String firstName,
        @NotNull(message = "Last Name is required")
        @Size(min = 2, max = 50, message = "min 2 char and max 50 char")
        String lastName,
        @NotNull(message = "Email is required")
        @Email
        @Size(min = 2, max = 50, message = "min 2 char and max 50 char")
        String email
) {
}
