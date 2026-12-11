package com.navera.navera_backend.services;

import com.navera.navera_backend.abstracts.UsersAccountService;
import com.navera.navera_backend.config.JwtHelper;
import com.navera.navera_backend.entities.PasswordRestToken;
import com.navera.navera_backend.entities.Users;
import com.navera.navera_backend.otds.LoginRequest;
import com.navera.navera_backend.otds.ResetPasswordRequest;
import com.navera.navera_backend.otds.SignupRequest;
import com.navera.navera_backend.reposotry.PasswordRestTokenRepo;
import com.navera.navera_backend.reposotry.UsersRepo;
import com.navera.navera_backend.shared.CustomResonseException;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

@Service
public class UsersAccountServiceImpl implements UsersAccountService {
    @Autowired
    private UsersRepo usersRepo;
    @Autowired
    private PasswordEncoder passwordEncoder;
    @Autowired
    private AuthenticationManager authenticationManager;

    @Autowired
    private JwtHelper jwtHelper;

    @Autowired
    private EmailService emailService;

    @Autowired
    private PasswordRestTokenRepo passwordRestTokenRepo;

    @Transactional
    @Override
    public void signup(SignupRequest signupRequest) {
        Users newUser = new Users();
        if (usersRepo.existsByUsername(signupRequest.username())) {
            throw CustomResonseException.BadRequest("Username already exists");
        }
        if (usersRepo.existsByEmail(signupRequest.email())) {
            throw CustomResonseException.BadRequest("this email " + signupRequest.email() + " already exists");
        }
        String token = UUID.randomUUID().toString();
        newUser.setAccountCreationToken(token);
        newUser.setVerified(false);
        newUser.setVerificationTokenExpiresAt(
                LocalDateTime.now().plusHours(24));
        newUser.setUsername(signupRequest.username());
        newUser.setPassword(passwordEncoder.encode(signupRequest.password()));
        newUser.setFirstName(signupRequest.firstName());
        newUser.setLastName(signupRequest.lastName());
        newUser.setEmail(signupRequest.email());
        newUser.setCreatedAt(LocalDateTime.now());
        usersRepo.save(newUser);

        emailService.sendAccountCreationEmail(newUser.getEmail(), token);
    }

    @Override
    public String login(LoginRequest loginRequest) {

        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(loginRequest.username(),
                        loginRequest.password())
        );

        Users user = usersRepo.findOneByUsername(loginRequest.username())
                .orElseThrow(() -> CustomResonseException.BadCredentials());
        if (!user.isVerified()) {
            throw CustomResonseException.BadRequest(
                    "Please verify your email first"
            );
        }

        Map<String, Object> customClaims = new HashMap<>();
        customClaims.put("userId", user.getUserId());
        return jwtHelper.generateToken(customClaims, user);

    }

    @Override
    public void verifyEmail(String token) {
        Users user = usersRepo.findByAccountCreationToken(token)
                .orElseThrow(() ->
                        CustomResonseException.BadRequest("Invalid token"));
        if (LocalDateTime.now()
                .isAfter(user.getVerificationTokenExpiresAt())) {

            throw CustomResonseException.BadRequest(
                    "Verification link expired"
            );
        }

        user.setVerified(true);
        user.setAccountCreationToken(null);
        user.setVerificationTokenExpiresAt(null);

        usersRepo.save(user);
    }

    @Transactional
    public void initiatePasswordRest(String username) {
        try {
            Users user = usersRepo.findOneByUsername(username)
                    .orElseThrow(() -> CustomResonseException.ResourseNotFound("Account not found"));
            String token = UUID.randomUUID().toString();
            LocalDateTime expiry = LocalDateTime.now().plusHours(1);

            PasswordRestToken restToken = new PasswordRestToken();
            restToken.setToken(token);
            restToken.setExpiryDate(expiry);
            restToken.setUser(user);

            passwordRestTokenRepo.save(restToken);
            emailService.sendResetPasswordEmail(user.getEmail(), token);
        } catch (Exception ex) {
            throw CustomResonseException.BadRequest("Sending rest password email failed");

        }

    }

    @Transactional
    @Override
    public void restPassword(ResetPasswordRequest resetPasswordRequest) {
        try {
            PasswordRestToken restToken = passwordRestTokenRepo.findOneByToken(resetPasswordRequest.token())
                    .orElseThrow(() -> CustomResonseException.BadRequest("Invalid token"));

            boolean isTokenExpired = restToken.getExpiryDate().isBefore(LocalDateTime.now());
            if (isTokenExpired) {
                passwordRestTokenRepo.delete(restToken);
                throw CustomResonseException.BadRequest("Token has expired, request a new one");
            }

            Users user = restToken.getUser();
            user.setPassword(passwordEncoder.encode(resetPasswordRequest.newPassword()));
            usersRepo.save(user);
            passwordRestTokenRepo.delete(restToken);
        } catch (Exception ex) {
            throw CustomResonseException.BadRequest("rest password failed");

        }
    }

}
