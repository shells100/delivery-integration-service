package com.example.orderapi.proxy;

import com.example.orderapi.model.OrderRequest;
import com.example.orderapi.model.OrderResponse;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.*;
import org.springframework.stereotype.Component;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.client.RestTemplate;

@Component
public class DeliveryRestTemplateProxy {
    private final RestTemplate restTemplate;
    @Value("${delivery.service.url}")
    private String baseUrl;

    public DeliveryRestTemplateProxy(RestTemplate restTemplate) {
        this.restTemplate = restTemplate;
    }

    public OrderResponse process(@RequestBody OrderRequest req,
                                                @RequestHeader String requestId) {
        HttpHeaders headers = new HttpHeaders();
        headers.add("requestId", requestId);
        HttpEntity<OrderRequest> entity = new HttpEntity<>(req, headers);

        return restTemplate.exchange(baseUrl + "/delivery/quote",
                HttpMethod.POST,
                entity,
                OrderResponse.class).getBody();
    }
}
