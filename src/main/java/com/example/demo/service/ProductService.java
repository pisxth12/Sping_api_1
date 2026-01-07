package com.example.demo.service;

import com.example.demo.apiResponse.ApiResponse;
import com.example.demo.dto.ProductRequest;
import com.example.demo.dto.ProductResponse;
import com.example.demo.model.Product;
import com.example.demo.repository.ProductRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;
@Service
public class ProductService {

    private final ProductRepository productRepository;

    public ProductService(ProductRepository productRepository){
        this.productRepository = productRepository;
    }

    public ApiResponse<ProductResponse> createProduct(ProductRequest request){
        System.out.println("=== DEBUG START ===");
        System.out.println("Request received: " + request);
        System.out.println("Name: " + request.getName());
        System.out.println("Price: " + request.getPrice());
        System.out.println("Price class: " + (request.getPrice() != null ? request.getPrice().getClass() : "null"));

        try{
            Product product = new Product();
            product.setName(request.getName());
            product.setDescription(request.getDescription());
            product.setPrice(request.getPrice());

            System.out.println("Product price set: " + product.getPrice());

            Product saved = productRepository.save(product);
            return ApiResponse.success("Product created", mapToResponse(saved));
        }catch (Exception e){
            System.out.println("ERROR: " + e.getMessage());
            e.printStackTrace(); // ADD THIS LINE
            return ApiResponse.error("Error"+ e.getMessage());
        }
    }

    public ApiResponse<List<ProductResponse>> getAllProducts(){
        try{
            List<ProductResponse> products = productRepository.findAll()
                    .stream()
                    .map(this::mapToResponse)
                    .collect(Collectors.toList());
            return ApiResponse.success(products);
        }catch (Exception e){
            return ApiResponse.error("Error"+ e.getMessage());
        }
    }

    public ApiResponse<ProductResponse> updatedProduct(Long id, ProductRequest request){
        try{
            return productRepository.findById(id)
                    .map(product -> {
                        product.setName(request.getName());
                        product.setDescription(request.getDescription());
                        product.setPrice(request.getPrice());
                        Product updated = productRepository.save(product);
                        return ApiResponse.success("Product updated", mapToResponse(updated));
                    }).orElse(ApiResponse.error("Product not found"));
        }catch (Exception e){
            return  ApiResponse.error("Error"+ e.getMessage());
        }
    }

    public ApiResponse<Void> deleteProduct(Long id){
        try{

            if(productRepository.existsById(id)){
                productRepository.deleteById(id);
                return ApiResponse.success("Product not found", null);
            }

            return ApiResponse.success("Product not found", null);

        }catch (Exception e){
            return ApiResponse.error("Error :"+ e.getMessage());
        }
    }

    private ProductResponse mapToResponse(Product product){
        ProductResponse response = new ProductResponse();
        response.setId(product.getId());
        response.setName(product.getName());
        response.setDescription(product.getDescription());
        response.setPrice(product.getPrice());
        response.setCreatedAt(product.getCreatedAt());
        response.setUpdatedAt(product.getUpdatedAt());
        return response;
    }

}
