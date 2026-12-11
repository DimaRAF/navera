package com.navera.navera_backend.services;

import com.navera.navera_backend.abstracts.UsersService;
import com.navera.navera_backend.entities.Users;
import com.navera.navera_backend.otds.UserUpdate;
import com.navera.navera_backend.reposotry.UsersRepo;
import com.navera.navera_backend.shared.CustomResonseException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
public class UsersServiceImpl implements UsersService {
    @Autowired
    private UsersRepo usersRepo;


    @Override
    public List<Users> findAll() {
        return usersRepo.findAll();
    }

    @PreAuthorize("@securityUtils.isOwner(#userId)")
    @Override
    public Users findOne(UUID userId) {
        Users user = usersRepo.findById(userId).
                orElseThrow(() -> CustomResonseException.ResourseNotFound("User with this id " + userId + " not found"));
        return user;
    }

    @PreAuthorize("@securityUtils.isOwner(#userId)")
    @Override
    public Users updateUser(UUID userId, UserUpdate userUpdate) {
        Users existingUser = usersRepo.findById(userId)
                .orElseThrow(() -> CustomResonseException.ResourseNotFound(
                        "User with this id " + userId + " not found"));

        existingUser.setFirstName(userUpdate.firstName());
        existingUser.setLastName(userUpdate.lastName());
        usersRepo.save(existingUser);
        return existingUser;
    }

    @PreAuthorize("@securityUtils.isOwner(#userId)")
    @Override
    public void deleteOneCareerPath(UUID userId) {
        Optional<Users> user = usersRepo.findById(userId);
        user.ifPresent(users -> usersRepo.deleteById(userId));
    }


}
