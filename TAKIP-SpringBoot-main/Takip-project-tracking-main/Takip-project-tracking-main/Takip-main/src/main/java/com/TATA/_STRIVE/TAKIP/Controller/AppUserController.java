package com.TATA._STRIVE.TAKIP.Controller;

import com.TATA._STRIVE.TAKIP.Entity.AppUser;
import com.TATA._STRIVE.TAKIP.Service.AppUserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/users")
public class AppUserController {
    @Autowired
    private  AppUserService service;




    // ✅ Get logged-in user's details
    @GetMapping("/me")
    public ResponseEntity<AppUser> getMyDetails(Authentication authentication)
    {
        String username = authentication.getName();
        return ResponseEntity.ok(service.getByUsername(username));
    }

    // ✅ Logged-in user updates their password
    @PutMapping("/me/password")
    public ResponseEntity<AppUser> updateMyPassword(@RequestBody String newPassword,
                                                    Authentication authentication)
    {
        String username = authentication.getName();
        return ResponseEntity.ok(service.updatePassword(username, newPassword));
    }

    // ✅ CEO creates a new user
    @PreAuthorize("hasRole('CEO')")
    @PostMapping
    public ResponseEntity<AppUser> createUser(@RequestBody AppUser user)
    {
        return ResponseEntity.ok(service.create(user));
    }

    // ✅ CEO or MANAGER can view all users
    @PreAuthorize("hasAnyRole('CEO','MANAGER')")
    @GetMapping
    public ResponseEntity<List<AppUser>> getAllUsers()
    {
        return ResponseEntity.ok(service.getAllUsers());
    }

    // ✅ CEO can delete a user
    @PreAuthorize("hasRole('CEO')")
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteUser(@PathVariable Integer id)
    {
        service.deleteUser(id);
        return ResponseEntity.noContent().build();
    }
}
