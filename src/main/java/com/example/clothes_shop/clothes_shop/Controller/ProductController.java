package com.example.clothes_shop.clothes_shop.Controller;

import com.example.clothes_shop.clothes_shop.Dto.request.ProductRequest;
import com.example.clothes_shop.clothes_shop.Dto.request.UserRequest;
import com.example.clothes_shop.clothes_shop.Entity.Product;
import com.example.clothes_shop.clothes_shop.Entity.User;
import com.example.clothes_shop.clothes_shop.Service.ProductService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/products")
public class ProductController {
    private final ProductService productService;

    public ProductController(ProductService productService) {
        this.productService = productService;
    }

    @PostMapping ("/add")
    public Product createProduct(@RequestBody ProductRequest request){
        return productService.addProduct();
    }
}
