package com.example.demo.controller;

import com.example.demo.apiResponse.ApiResponse;
import com.example.demo.dto.ProductResponse;
import com.example.demo.service.ProductService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/products")
public class ProductController {
    private final ProductService productService;

    public ProductController(ProductService productService){
        this.productService = productService;
    }

    @GetMapping
    public ApiResponse<List<ProductResponse>> getAllProducts(){
        return productService.getAllProducts();
    }

    @GetMapping("/{id}")
    public ApiResponse<ProductResponse> getProductById(@PathVariable Long id){
        return productService.getAllProducts().getData()
                .stream()
                .filter(p -> p.getId().equals(id))
                .findFirst()
                .map(p-> ApiResponse.success(p))
                .orElse(ApiResponse.error("Product not  found"));
    }
}
