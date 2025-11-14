package com.example.clothes_shop.clothes_shop.Service;

import com.example.clothes_shop.clothes_shop.Dto.request.UserRequest;
import com.example.clothes_shop.clothes_shop.Entity.User;
import com.example.clothes_shop.clothes_shop.Repository.UserRepository;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class UserService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
        this.passwordEncoder = new BCryptPasswordEncoder();
    }

    public User createUser(UserRequest request) {
        //Tao user
        User user = new User();
        user.setUsername(request.getUsername());
        //Ma hoa mat khau
        user.setPassword(passwordEncoder.encode(request.getPassword()));
        if(request.getRole().equals("ROLE_ADMIN")){
            user.setRole(request.getRole());
        }

        //Truy van luu doi tuong
        return userRepository.save(user);
    }
}
