package com.task7.payment.client;

import com.task7.payment.exception.ProductServiceException;
import org.springframework.http.HttpStatus;
import org.springframework.http.client.ClientHttpResponse;
import org.springframework.stereotype.Component;
import org.springframework.web.client.ResponseErrorHandler;

import java.io.IOException;

@Component
public class ProductServiceErrorHandler implements ResponseErrorHandler {

    @Override
    public boolean hasError(ClientHttpResponse response) throws IOException {
        return response.getStatusCode().is4xxClientError() || response.getStatusCode().is5xxServerError();
    }

    @Override
    public void handleError(ClientHttpResponse response) throws IOException {
        HttpStatus statusCode = (HttpStatus) response.getStatusCode();
        
        if (statusCode.is4xxClientError()) {
            if (statusCode == HttpStatus.NOT_FOUND) {
                throw new ProductServiceException("Resource not found in Product Service", statusCode);
            }
            throw new ProductServiceException("Client error from Product Service: " + statusCode.getReasonPhrase(), statusCode);
        }
        
        if (statusCode.is5xxServerError()) {
            throw new ProductServiceException("Product Service server error", statusCode);
        }
    }
}