package com.task7.product.controller;

import com.task7.product.dto.ProductResponseDto;
import com.task7.product.service.ProductService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.List;

@RestController
@RequestMapping("/products")
@RequiredArgsConstructor
public class ProductController {

    private final ProductService productService;

    @GetMapping("/user/{userId}")
    public List<ProductResponseDto> getProductsByUserId(@PathVariable Long userId) {
        return productService.getProductsByUserId(userId);
    }

    @GetMapping("/{productId}")
    public ProductResponseDto getProductById(@PathVariable Long productId) {
        return productService.getProductById(productId);
    }

    @GetMapping("/account/{accountNumber}")
    public ProductResponseDto getProductByAccountNumber(@PathVariable String accountNumber) {
        return productService.getProductByAccountNumber(accountNumber);
    }

    @GetMapping("/{productId}/balance/sufficient")
    public Boolean hasSufficientBalance(
            @PathVariable Long productId,
            @RequestParam BigDecimal amount) {
        return productService.hasSufficientBalance(productId, amount);
    }

    @PostMapping("/{productId}/withdraw")
    @ResponseStatus(HttpStatus.OK)
    public ProductResponseDto withdraw(
            @PathVariable Long productId,
            @RequestParam BigDecimal amount) {
        return productService.withdraw(productId, amount);
    }

    @PostMapping("/{productId}/deposit")
    @ResponseStatus(HttpStatus.OK)
    public ProductResponseDto deposit(
            @PathVariable Long productId,
            @RequestParam BigDecimal amount) {
        return productService.deposit(productId, amount);
    }
}