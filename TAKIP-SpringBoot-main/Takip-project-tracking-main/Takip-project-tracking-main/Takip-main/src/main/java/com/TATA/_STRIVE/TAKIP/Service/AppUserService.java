package com.TATA._STRIVE.TAKIP.Service;

import com.TATA._STRIVE.TAKIP.Entity.AppUser;
import com.TATA._STRIVE.TAKIP.Repository.AppUserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AppUserService {
    @Autowired
    private  AppUserRepository repository;
    private  PasswordEncoder passwordEncoder;

    public AppUserService(AppUserRepository repository, PasswordEncoder passwordEncoder) {
        this.repository = repository;
        this.passwordEncoder = passwordEncoder;
    }

    public AppUser getByUsername(String username) {
        return repository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("User not found: " + username));
    }

    public AppUser create(AppUser user) {
        user.setPassword(passwordEncoder.encode(user.getPassword())); // hash password
        return repository.save(user);
    }

    public AppUser updatePassword(String username, String newPassword) {
        AppUser user = getByUsername(username);
        user.setPassword(passwordEncoder.encode(newPassword));
        return repository.save(user);
    }

    public List<AppUser> getAllUsers() {
        return repository.findAll();
    }

    public void deleteUser(Integer id) {
        repository.deleteById(id);
    }
}
