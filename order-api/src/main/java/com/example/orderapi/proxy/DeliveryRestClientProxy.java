package com.example.orderapi.proxy;

import com.example.orderapi.model.OrderRequest;
import com.example.orderapi.model.OrderResponse;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;

@Component
public class DeliveryRestClientProxy {
    private final RestClient restClient;
    @Value("${delivery.service.url}")
    private String baseUrl;

    public DeliveryRestClientProxy(RestClient restClient) {
        this.restClient = restClient;
    }

    public OrderResponse process(OrderRequest req, String requestId) {
        return restClient.post()
                .uri(baseUrl + "/delivery/quote")
                .header("requestId", requestId)
                .body(req)
                .retrieve()
                .body(OrderResponse.class);
    }
}
