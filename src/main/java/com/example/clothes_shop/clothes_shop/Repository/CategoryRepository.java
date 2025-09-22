package com.example.clothes_shop.clothes_shop.Repository;

import com.example.clothes_shop.clothes_shop.Entity.Category;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CategoryRepository extends JpaRepository<Category,Integer> {
    Category findById(String name);
}
