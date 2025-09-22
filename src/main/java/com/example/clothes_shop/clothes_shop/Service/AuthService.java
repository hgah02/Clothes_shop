package com.example.clothes_shop.clothes_shop.Service;

import com.example.clothes_shop.clothes_shop.Config.JwtUtil;
import com.example.clothes_shop.clothes_shop.Entity.User;
import com.example.clothes_shop.clothes_shop.Repository.UserRepository;

import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.Optional;

@Service
public class AuthService {
    private final UserRepository userRepository;
    private final JwtUtil jwtUtil;
    private final PasswordEncoder passwordEncoder;

    //constructor injector
    public AuthService(UserRepository userRepository) {
        this.userRepository = userRepository;
        this.passwordEncoder = new BCryptPasswordEncoder();
        this.jwtUtil = new JwtUtil();
    }

    public Optional<String> login(String username, String password) {
        User user = userRepository.findByUsername(username);
        if (user != null && passwordEncoder.matches(password, user.getPassword())) {
            String token = jwtUtil.generateToken(user.getUsername());
            return Optional.of(token);
        }
        return Optional.empty();
    }
}
