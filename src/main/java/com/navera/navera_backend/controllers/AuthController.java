package com.navera.navera_backend.controllers;

import com.navera.navera_backend.abstracts.UsersAccountService;
import com.navera.navera_backend.otds.LoginRequest;
import com.navera.navera_backend.otds.ResetPasswordRequest;
import com.navera.navera_backend.otds.SignupRequest;
import com.navera.navera_backend.shared.GlobaleResponse;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
public class AuthController {
    @Autowired
    private UsersAccountService usersAccountService;

    @PostMapping("/signup")
    public ResponseEntity<GlobaleResponse<String>> signup(@RequestBody @Valid SignupRequest signupRequest) {
        usersAccountService.signup(signupRequest);
        return new ResponseEntity<>(new GlobaleResponse<>("Signed Up"), HttpStatus.CREATED);
    }

    @PostMapping("/login")
    public ResponseEntity<GlobaleResponse<String>> login(@RequestBody @Valid LoginRequest loginRequest) {
        String token = usersAccountService.login(loginRequest);
        return new ResponseEntity<>(new GlobaleResponse<>(
                token), HttpStatus.CREATED);
    }

    @PostMapping("/verify-email")
    public ResponseEntity<GlobaleResponse<String>> verifyEmail(@RequestParam String token) {
        usersAccountService.verifyEmail(token);
        return new ResponseEntity<>(new GlobaleResponse<>("Email verified successfully"), HttpStatus.OK);
    }

    @PostMapping("/forgot-password/{username}")
    public ResponseEntity<GlobaleResponse<String>> forgotPassword(@PathVariable String username) {
        usersAccountService.initiatePasswordRest(username);
        return new ResponseEntity<>(new GlobaleResponse<>("Password reset email sent."), HttpStatus.OK);
    }

    @PostMapping("/reset-password")
    public ResponseEntity<GlobaleResponse<String>> resetPassword(@RequestBody @Valid ResetPasswordRequest resetPasswordRequest) {
        usersAccountService.restPassword(resetPasswordRequest);
        return new ResponseEntity<>(new GlobaleResponse<>("Password has been reset successfully"), HttpStatus.OK);
    }


}
