package com.example.clothes_shop.clothes_shop.Controller;

import com.example.clothes_shop.clothes_shop.Dto.request.ProductRequest;
import com.example.clothes_shop.clothes_shop.Entity.Product;
import com.example.clothes_shop.clothes_shop.Repository.ProductRepository;
import com.example.clothes_shop.clothes_shop.Service.ProductService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/products")
public class ProductController {
    private final ProductService productService;
    private final ProductRepository productRepository;

    public ProductController(ProductService productService, ProductRepository productRepository) {
        this.productService = productService;
        this.productRepository = productRepository;
    }

    //Them san product
    @PostMapping
    public ResponseEntity<?> addProduct(@RequestBody ProductRequest productRequest, @RequestHeader("Authorization") String token) {
        Product product = productService.addProduct(productRequest, token);
        return ResponseEntity.ok(product);
    }
}
