package org.utsav.mvcintern.service;


import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.utsav.mvcintern.model.User;
import org.utsav.mvcintern.repository.UserRepository;

import java.util.Optional;

@Service
public class AuthService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder = new BCryptPasswordEncoder();

    public AuthService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public boolean signup(String fullName, String email, String rawPassword) {
        if (userRepository.existsByEmail(email)) {
            return false;
        }
        String hash = passwordEncoder.encode(rawPassword);
        userRepository.save(fullName, email, hash);
        return true;
    }

    public Optional<User> authenticate(String email, String rawPassword) {
        return userRepository.findByEmail(email)
                .filter(user -> passwordEncoder.matches(rawPassword, user.getPassword()));
    }
}
