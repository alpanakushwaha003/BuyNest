package com.OfBizMart.ecommerce.controller;
import org.springframework.web.bind.annotation.*;
import com.OfBizMart.ecommerce.dto.*;
import com.OfBizMart.ecommerce.service.ProductService;
import org.springframework.security.access.prepost.PreAuthorize;

@RestController
@RequestMapping("/product")
public class ProductController {

    private final ProductService productService;

    public ProductController(ProductService productService) {
        this.productService = productService;
    }
    @PreAuthorize("hasAuthority('PRODUCT_CREATE')")
    @PostMapping
    public ProductResponseDTO createProduct(
            @RequestBody CreateProductDTO dto) {
        return productService.createProduct(dto);
    }
    @PreAuthorize("hasAuthority('PRODUCT_UPDATE')")
    @PutMapping("/{id}")
    public ProductResponseDTO updateProduct(
            @PathVariable Long id,
            @RequestBody UpdateProductDTO dto) {
        return productService.updateProduct(id, dto);
    }
    @PreAuthorize("hasAuthority('PRODUCT_DELETE')")
    @DeleteMapping("/{id}")
    public void deleteProduct(@PathVariable Long id) {
        productService.deleteProduct(id);
    }
}

