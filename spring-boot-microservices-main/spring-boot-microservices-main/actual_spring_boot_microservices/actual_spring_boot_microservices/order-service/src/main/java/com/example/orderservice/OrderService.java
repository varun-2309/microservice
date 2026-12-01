package com.example.orderservice;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;
import org.springframework.web.client.RestClientException;

@Service
public class OrderService {

    private final RestClient userRestClient;
    private final RestClient productRestClient;

    public OrderService(
            @Qualifier("userRestClient") RestClient userRestClient,
            @Qualifier("productRestClient") RestClient productRestClient) {
        this.userRestClient = userRestClient;
        this.productRestClient = productRestClient;
    }

    public OrderResponse createOrder(int userId, int productId, int quantity) {
        if (quantity <= 0) {
            throw new IllegalArgumentException("Quantity must be greater than zero");
        }

        try {
            // HTTP call to the independently running User Service (port 8081)
            UserResponse user = userRestClient.get()
                    .uri("/users/{id}", userId)
                    .retrieve()
                    .body(UserResponse.class);

            // HTTP call to the independently running Product Service (port 8082)
            ProductResponse product = productRestClient.get()
                    .uri("/products/{id}", productId)
                    .retrieve()
                    .body(ProductResponse.class);

            if (user == null || product == null) {
                throw new IllegalStateException("A dependent service returned an empty response");
            }

            double total = product.price() * quantity;

            return new OrderResponse(
                    1001,
                    user.id(),
                    user.name(),
                    product.id(),
                    product.name(),
                    quantity,
                    total);
        } catch (RestClientException ex) {
            throw new DependencyServiceException(
                    "Could not retrieve user or product. Check that User Service (8081) "
                    + "and Product Service (8082) are running and that the IDs exist.", ex);
        }
    }
}
