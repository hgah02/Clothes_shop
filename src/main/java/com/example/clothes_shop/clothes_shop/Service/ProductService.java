package com.example.clothes_shop.clothes_shop.Service;

import com.example.clothes_shop.clothes_shop.Config.JwtUtil;
import com.example.clothes_shop.clothes_shop.Dto.request.ProductRequest;
import com.example.clothes_shop.clothes_shop.Entity.Category;
import com.example.clothes_shop.clothes_shop.Entity.Product;
import com.example.clothes_shop.clothes_shop.Entity.User;
import com.example.clothes_shop.clothes_shop.Repository.CategoryRepository;
import com.example.clothes_shop.clothes_shop.Repository.ProductRepository;
import com.example.clothes_shop.clothes_shop.Repository.UserRepository;
import org.springframework.stereotype.Service;

@Service
public class ProductService {
    private final ProductRepository productRepository;
    private final UserRepository userRepository;
    private final CategoryRepository categoryRepository;
    private final JwtUtil jwtUtil;

    public ProductService(ProductRepository productRepository, UserRepository userRepository, CategoryRepository categoryRepository, JwtUtil jwtUtil) {
        this.productRepository = productRepository;
        this.userRepository = userRepository;
        this.categoryRepository = categoryRepository;
        this.jwtUtil = jwtUtil;
    }

    public Product addProduct(ProductRequest productRequest, String token) {
        String userId = jwtUtil.extractUserId(token);

        User user = userRepository.findById(Long.parseLong(userId))
                .orElseThrow(() -> new RuntimeException("Khong tim thay user"));

        //Kiem tra role
        if(!"ADMIN".equals(user.getRole().name())){
            throw new RuntimeException("Chi admin moi duoc tao san pham");
        }

        //Lay category tu db
        Category category = categoryRepository.findByName(productRequest.getCategory_name())
                .orElseThrow(() -> new RuntimeException("Khong tim thay category"));

        //Tao Product
        Product product = new Product();
        product.setName(productRequest.getName());
        product.setPrice(productRequest.getPrice());
        product.setStock(productRequest.getStock());
        product.setCategory(category);
        product.setCreatedBy(user);
        product.setImage_url(productRequest.getImage_url());

        //Lưu DB
        return productRepository.save(product);
    }
}
