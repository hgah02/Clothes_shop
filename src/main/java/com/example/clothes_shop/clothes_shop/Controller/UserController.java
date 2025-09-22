package com.example.clothes_shop.clothes_shop.Controller;

import com.example.clothes_shop.clothes_shop.Dto.request.UserRequest;
import com.example.clothes_shop.clothes_shop.Entity.User;
import com.example.clothes_shop.clothes_shop.Service.UserService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/users")
public class UserController {
    private final UserService userService;

    //injection
    public UserController(UserService userService) {
        this.userService = userService;
    }

    @PostMapping("/add")
    public User createUser(@RequestBody UserRequest request){
        return userService.createUser(request);
    }
}
