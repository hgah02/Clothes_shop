package com.example.clothes_shop.clothes_shop.Repository;

import com.example.clothes_shop.clothes_shop.Entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User,Long> {
    User findByUsername(String username);
}
