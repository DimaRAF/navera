package com.navera.navera_backend.utils;

import com.navera.navera_backend.reposotry.UsersRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Component;

import java.util.UUID;

@Component
public class SecurityUtils {
    @Autowired
    private UsersRepo usersRepo;

    public boolean isOwner(UUID incomingUserId) {
        final Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        final UserDetails userDetails = (UserDetails) authentication.getPrincipal();
        return usersRepo.isOwner(userDetails.getUsername(), incomingUserId);
    }
}