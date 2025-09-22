package com.example.clothes_shop.clothes_shop.Controller;


import com.example.clothes_shop.clothes_shop.Dto.request.LoginRequest;
import com.example.clothes_shop.clothes_shop.Dto.response.LoginResponse;
import com.example.clothes_shop.clothes_shop.Service.AuthService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Optional;

@RestController
@RequestMapping("/api/users")
public class AuthController {

    private final AuthService authService;

    public AuthController(AuthService authService){
        this.authService = authService;
    }

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody LoginRequest loginRequest){
        //goi AuthService xu ly dang nhap
        Optional<String> token = authService.login(loginRequest.getUsername(), loginRequest.getPassword());

        if(token.isPresent()){
            //tra JWT token ve cho client
            return ResponseEntity.ok(new LoginResponse(token.get()));
        }else{
            // nếu sai username/password
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("Invalid credentials");
        }
    }
}
