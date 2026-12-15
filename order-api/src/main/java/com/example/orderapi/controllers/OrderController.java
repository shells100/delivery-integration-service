package com.example.orderapi.controllers;

import com.example.orderapi.model.OrderRequest;
import com.example.orderapi.model.OrderResponse;
import com.example.orderapi.proxy.DeliveryProxy;
import com.example.orderapi.proxy.DeliveryRestTemplateProxy;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RestController;

import java.util.UUID;

@RestController
public class OrderController {
    private final DeliveryProxy proxy;
    private final DeliveryRestTemplateProxy restProxy;

    public OrderController(DeliveryProxy proxy, DeliveryRestTemplateProxy restProxy) {
        this.proxy = proxy;
        this.restProxy = restProxy;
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
}
