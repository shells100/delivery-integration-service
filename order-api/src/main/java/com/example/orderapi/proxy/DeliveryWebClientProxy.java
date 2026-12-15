package com.example.orderapi.proxy;

import com.example.orderapi.model.OrderRequest;
import com.example.orderapi.model.OrderResponse;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Mono;

@Component
public class DeliveryWebClientProxy {
    private final WebClient webClient;
    @Value("${delivery.service.url}")
    private String baseUrl;

    public DeliveryWebClientProxy(WebClient webClient) {
        this.webClient = webClient;
    }

    public Mono<OrderResponse> process(OrderRequest req, String requestId) {
        return webClient.post()
                .uri(baseUrl + "/delivery/quote")
                .header("requestId", requestId)
                .body(Mono.just(req), OrderRequest.class)
                .retrieve()
                .bodyToMono(OrderResponse.class);
    }
}
