package com.example.orderapi.controllers;

import com.example.orderapi.model.OrderRequest;
import com.example.orderapi.model.OrderResponse;
import com.example.orderapi.proxy.*;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RestController;
import reactor.core.publisher.Mono;

import java.util.UUID;

@RestController
public class OrderController {
    private final DeliveryProxy proxy;
    private final DeliveryRestTemplateProxy restProxy;
    private final DeliveryWebClientProxy webClientProxy;
    private final DeliveryRestClientProxy restClientProxy;
    private final DeliveryHttpService httpServiceProxy;

    public OrderController(DeliveryProxy proxy,
                           DeliveryRestTemplateProxy restProxy,
                           DeliveryWebClientProxy webClientProxy,
                           DeliveryRestClientProxy restClientProxy,
                           DeliveryHttpService httpServiceProxy) {
        this.proxy = proxy;
        this.restProxy = restProxy;
        this.webClientProxy = webClientProxy;
        this.restClientProxy = restClientProxy;
        this.httpServiceProxy = httpServiceProxy;
    }

    @PostMapping("/orders/delivery-quote")
    public ResponseEntity<OrderResponse> process(@RequestBody OrderRequest req) {
        String requestId = String.valueOf(UUID.randomUUID());
        OrderResponse res = proxy.process(req, requestId);

        return ResponseEntity.status(HttpStatus.OK)
                .header("requestId", requestId)
                .body(res);
    }

    @PostMapping("/orders/delivery-quote/rest-template")
    public ResponseEntity<OrderResponse> processRest(@RequestBody OrderRequest req) {
        String requestId = String.valueOf(UUID.randomUUID());
        OrderResponse res = restProxy.process(req, requestId);

        return ResponseEntity.status(HttpStatus.OK)
                .header("requestId", requestId)
                .body(res);
    }

    @PostMapping("/orders/delivery-quote/web-client")
    public ResponseEntity<Mono<OrderResponse>> processWeb(@RequestBody OrderRequest req) {
        String requestId = String.valueOf(UUID.randomUUID());
        Mono<OrderResponse> res = webClientProxy.process(req, requestId);

        return ResponseEntity.status(HttpStatus.OK)
                .header("requestId", requestId)
                .body(res);
    }

    @PostMapping("/orders/delivery-quote/rest-client")
    public ResponseEntity<OrderResponse> processRestClient(@RequestBody OrderRequest req) {
        String requestId = String.valueOf(UUID.randomUUID());
        OrderResponse res = restClientProxy.process(req, requestId);

        return ResponseEntity.status(HttpStatus.OK)
                .header("requestId", requestId)
                .body(res);
    }

    @PostMapping("/orders/delivery-quote/http-service")
    public ResponseEntity<OrderResponse> processHttpService(@RequestBody OrderRequest req) {


        String requestId = String.valueOf(UUID.randomUUID());
        OrderResponse res = httpServiceProxy.process(req, requestId);

        return ResponseEntity.status(HttpStatus.OK)
                .header("requestId", requestId)
                .body(res);
    }
}
