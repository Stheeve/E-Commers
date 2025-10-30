package com.ads.product.service;


import com.ads.product.dto.*;
import com.ads.product.exception.ProductNotFoundException;
import com.ads.product.model.*;
import com.ads.product.repository.*;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class ProductService {
    private final ProductRepository productRepository;
    private final ProductCategoryRepository categoryRepository;

    public ProductResponse createProduct(ProductRequest request) {
        ProductCategory category = categoryRepository.findById(request.getCategoryId())
                .orElseThrow(() -> new ProductNotFoundException("Categoría no encontrada"));

        Product product = new Product(null, request.getName(), request.getPrice(), request.getStock(), category);
        Product saved = productRepository.save(product);

        ProductResponse response = new ProductResponse();
        response.setId(saved.getId());
        response.setName(saved.getName());
        response.setPrice(saved.getPrice());
        response.setStock(saved.getStock());
        response.setCategoryName(category.getName());
        return response;
    }

    public ProductResponse getProductById(Long id) {
        Product product = productRepository.findById(id)
                .orElseThrow(() -> new ProductNotFoundException("Producto no encontrado"));

        ProductResponse response = new ProductResponse();
        response.setId(product.getId());
        response.setName(product.getName());
        response.setPrice(product.getPrice());
        response.setStock(product.getStock());
        response.setCategoryName(product.getCategory().getName());
        return response;
    }
}

