package com.task7.product.mapper;

import com.task7.product.dto.ProductResponseDto;
import com.task7.product.entity.Product;
import org.springframework.stereotype.Component;

@Component
public class ProductMapper {

    public ProductResponseDto toResponseDto(Product product) {
        if (product == null) {
            return null;
        }

        return ProductResponseDto.builder()
                .id(product.getId())
                .accountNumber(product.getAccountNumber())
                .balance(product.getBalance())
                .type(product.getType().name())
                .typeDescription(product.getType().getDescription())
                .userId(product.getUser().getId())
                .username(product.getUser().getUsername())
                .isActive(product.getIsActive())
                .build();
    }
}