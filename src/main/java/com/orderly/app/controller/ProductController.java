package com.orderly.app.controller;

import com.orderly.app.model.dto.ProductRequest;
import com.orderly.app.model.dto.ProductResponse;
import com.orderly.app.model.entity.Product;
import com.orderly.app.service.ProductService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import jakarta.validation.Valid;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/products")
public class ProductController {

    private final ProductService productService;

    public ProductController(ProductService productService) {
        this.productService = productService;
    }

    // List all products
    @GetMapping
    @PreAuthorize("hasRole('USER')")
    public List<ProductResponse> getAll() {
        return productService.findAll().stream()
                .map(this::toResponseDTO)
                .collect(Collectors.toList());
    }

    // Get product by ID
    @GetMapping("/{id}")
    @PreAuthorize("hasRole('ROLE_ADMIN')")
    public ResponseEntity<ProductResponse> getById(@PathVariable UUID id) {
        return productService.findById(id)
                .map(product -> ResponseEntity.ok(toResponseDTO(product)))
                .orElse(ResponseEntity.notFound().build());
    }

    // Create product
    @PostMapping
    @PreAuthorize("hasRole('ROLE_ADMIN')")
    public ResponseEntity<ProductResponse> create(@Valid @RequestBody ProductRequest requestDTO) {
        Product product = toEntity(requestDTO);
        Product saved = productService.save(product);
        return ResponseEntity.ok(toResponseDTO(saved));
    }

    // Update product
    @PutMapping("/{id}")
    @PreAuthorize("hasRole('ROLE_ADMIN')")
    public ResponseEntity<ProductResponse> update(@PathVariable UUID id,
                                                     @Valid @RequestBody ProductRequest requestDTO) {
        return productService.findById(id)
                .map(existing -> {
                    existing.setName(requestDTO.getName());
                    existing.setDescription(requestDTO.getDescription());
                    existing.setCategory(requestDTO.getCategory());
                    existing.setPrice(requestDTO.getPrice());
                    existing.setAvailable(requestDTO.isAvailable());
                    existing.setPreparationTime(requestDTO.getPreparationTime());
                    Product updated = productService.save(existing);
                    return ResponseEntity.ok(toResponseDTO(updated));
                })
                .orElse(ResponseEntity.notFound().build());
    }

    // Delete product
    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('ROLE_ADMIN')")
    public ResponseEntity<Void> delete(@PathVariable UUID id) {
        productService.deleteById(id);
        return ResponseEntity.noContent().build();
    }

    // Mappers
    private ProductResponse toResponseDTO(Product product) {
        return ProductResponse.builder()
                .id(product.getId())
                .name(product.getName())
                .description(product.getDescription())
                .category(product.getCategory())
                .price(product.getPrice())
                .available(product.isAvailable())
                .preparationTime(product.getPreparationTime())
                .build();
    }

    private Product toEntity(ProductRequest dto) {
        return Product.builder()
                .name(dto.getName())
                .description(dto.getDescription())
                .category(dto.getCategory())
                .price(dto.getPrice())
                .available(dto.isAvailable())
                .preparationTime(dto.getPreparationTime())
                .build();
    }
}