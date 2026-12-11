package com.navera.navera_backend.abstracts;

import com.navera.navera_backend.otds.LoginRequest;
import com.navera.navera_backend.otds.ResetPasswordRequest;
import com.navera.navera_backend.otds.SignupRequest;
import jakarta.validation.Valid;

public interface UsersAccountService {
    void signup(SignupRequest signupRequest);

    String login(@Valid LoginRequest loginRequest);

    void verifyEmail(String token);

    void initiatePasswordRest(String username);

    void restPassword(@Valid ResetPasswordRequest resetPasswordRequest);
}
