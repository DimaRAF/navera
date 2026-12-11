package com.navera.navera_backend.controllers;

import com.navera.navera_backend.abstracts.UsersService;
import com.navera.navera_backend.entities.Users;
import com.navera.navera_backend.otds.UserUpdate;
import com.navera.navera_backend.shared.GlobaleResponse;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/users")
public class UsersController {
    @Autowired
    private UsersService usersService;


    @GetMapping
    public ResponseEntity<GlobaleResponse<List<Users>>> findAll() {
        List<Users> users = usersService.findAll();
        return new ResponseEntity<>(new GlobaleResponse<>(users), HttpStatus.OK);
    }

    //controller should take the request from client then validate forward it to the service then return the result to the client
    @GetMapping("/{userId}")
    public ResponseEntity<GlobaleResponse<Users>> findOne(@PathVariable UUID userId) {
        Users user = usersService.findOne(userId);
        return new ResponseEntity<>(new GlobaleResponse<>(user), HttpStatus.OK);
    }

    @PutMapping("/{userId}")
    public ResponseEntity<GlobaleResponse<Users>> updateCareerPath(@PathVariable UUID userId,
                                                                   @RequestBody @Valid UserUpdate userUpdate) {
        Users existingUser = usersService.updateUser(userId, userUpdate);
        return new ResponseEntity<>(new GlobaleResponse<>(existingUser), HttpStatus.OK);
    }

    @DeleteMapping("/{userId}")
    public ResponseEntity<Void> deleteOneCareerPath(@PathVariable UUID userId) {
        usersService.deleteOneCareerPath(userId);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }

}
