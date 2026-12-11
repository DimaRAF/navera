package com.navera.navera_backend.abstracts;

import com.navera.navera_backend.entities.Users;
import com.navera.navera_backend.otds.UserUpdate;
import jakarta.validation.Valid;

import java.util.List;
import java.util.UUID;

public interface UsersService {
    List<Users> findAll();

    Users findOne(UUID userId);

    Users updateUser(UUID userId, @Valid UserUpdate userUpdate);

    void deleteOneCareerPath(UUID userId);


}
