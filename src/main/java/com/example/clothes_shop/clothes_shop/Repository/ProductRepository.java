package com.example.clothes_shop.clothes_shop.Repository;

import com.example.clothes_shop.clothes_shop.Entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ProductRepository extends JpaRepository<Product,Long> {

}
