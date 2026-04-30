package com.task7.payment.client;

import com.task7.payment.dto.ProductResponseDto;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

import java.math.BigDecimal;
import java.util.Arrays;
import java.util.List;

@Slf4j
@Component
@RequiredArgsConstructor
public class ProductServiceClient {

    private final RestTemplate restTemplate;

    @Value("${product.service.url}")
    private String productServiceUrl;

    private static final String PRODUCTS_ENDPOINT = "/products";

    public List<ProductResponseDto> getProductsByUserId(Long userId) {
        String url = productServiceUrl + PRODUCTS_ENDPOINT + "/user/" + userId;
        log.debug("Calling Product Service: GET {}", url);

        ProductResponseDto[] products = restTemplate.getForObject(url, ProductResponseDto[].class);
        return Arrays.asList(products);
    }

    public ProductResponseDto getProductById(Long productId) {
        String url = productServiceUrl + PRODUCTS_ENDPOINT + "/" + productId;
        log.debug("Calling Product Service: GET {}", url);

        return restTemplate.getForObject(url, ProductResponseDto.class);
    }

    public boolean hasSufficientBalance(Long productId, BigDecimal amount) {
        String url = productServiceUrl + PRODUCTS_ENDPOINT + "/" + productId + "/balance/sufficient?amount=" + amount;
        log.debug("Calling Product Service: GET {}", url);

        Boolean result = restTemplate.getForObject(url, Boolean.class);
        return result != null && result;
    }

    public ProductResponseDto withdraw(Long productId, BigDecimal amount) {
        String url = productServiceUrl + PRODUCTS_ENDPOINT + "/" + productId + "/withdraw?amount=" + amount;
        log.debug("Calling Product Service: POST {}", url);

        return restTemplate.postForObject(url, null, ProductResponseDto.class);
    }
}