package com.FullStack.Delivery_Management_Platform.controller;

import com.FullStack.Delivery_Management_Platform.dto.product.ProductRequestDTO;
import com.FullStack.Delivery_Management_Platform.dto.product.ProductResponseDTO;
import com.FullStack.Delivery_Management_Platform.service.ProductService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.List;

@RestController
@RequestMapping("/api/products")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class ProductController
{
    private final ProductService productService;

    // CREATE PRODUCT
    // POST : /api/products
    @PostMapping
    public ResponseEntity<ProductResponseDTO> createProduct(
            @Valid @RequestBody ProductRequestDTO dto)
    {
        ProductResponseDTO product = productService.createProduct(dto);

        return new ResponseEntity<>(product, HttpStatus.CREATED);
    }

    // UPDATE PRODUCT
    // PUT : /api/products/{id}
    @PutMapping("/{id}")
    public ResponseEntity<ProductResponseDTO> updateProduct(
            @PathVariable Long id,
            @Valid @RequestBody ProductRequestDTO dto)
    {
        ProductResponseDTO product = productService.updateProduct(id, dto);

        return ResponseEntity.ok(product);
    }

    // DELETE PRODUCT
    // DELETE : /api/products/{id}
    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteProduct(
            @PathVariable Long id)
    {
        productService.deleteProduct(id);

        return ResponseEntity.ok("Product deleted successfully.");
    }

    // GET PRODUCT BY ID
    // GET : /api/products/{id}
    @GetMapping("/{id}")
    public ResponseEntity<ProductResponseDTO> getProductById(
            @PathVariable Long id)
    {
        ProductResponseDTO product = productService.getProductById(id);

        return ResponseEntity.ok(product);
    }

    // GET ALL PRODUCTS
    // GET : /api/products
    @GetMapping
    public ResponseEntity<List<ProductResponseDTO>> getAllProducts()
    {
        List<ProductResponseDTO> products = productService.getAllProducts();

        return ResponseEntity.ok(products);
    }

    // GET PRODUCTS BY CATEGORY
    // GET : /api/products/category/{category}
    @GetMapping("/category/{category}")
    public ResponseEntity<List<ProductResponseDTO>> getProductsByCategory(
            @PathVariable String category)
    {
        List<ProductResponseDTO> products =
                productService.getProductsByCategory(category);

        return ResponseEntity.ok(products);
    }

    // GET AVAILABLE PRODUCTS
    // GET : /api/products/available
    @GetMapping("/available")
    public ResponseEntity<List<ProductResponseDTO>> getAvailableProducts()
    {
        List<ProductResponseDTO> products =
                productService.getAvailableProducts();

        return ResponseEntity.ok(products);
    }

    // GET PRODUCTS BY SHOP
    // GET : /api/products/shop/{shopId}
    @GetMapping("/shop/{shopId}")
    public ResponseEntity<List<ProductResponseDTO>> getProductsByShop(
            @PathVariable Long shopId)
    {
        List<ProductResponseDTO> products =
                productService.getProductsByShop(shopId);

        return ResponseEntity.ok(products);
    }

    // GET PRODUCTS BY MAX PRICE
    // GET : /api/products/price/{price}
    @GetMapping("/price/{price}")
    public ResponseEntity<List<ProductResponseDTO>> getProductsByMaxPrice(
            @PathVariable BigDecimal price)
    {
        List<ProductResponseDTO> products =
                productService.getProductsByMaxPrice(price);

        return ResponseEntity.ok(products);
    }
}
