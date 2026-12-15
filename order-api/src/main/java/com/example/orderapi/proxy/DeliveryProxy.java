package com.example.orderapi.proxy;

import com.example.orderapi.model.OrderRequest;
import com.example.orderapi.model.OrderResponse;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;

@FeignClient(name = "delivery",
        url = "${delivery.service.url}")
public interface DeliveryProxy {
    @PostMapping("/delivery/quote")
    public OrderResponse process(@RequestBody OrderRequest req,
                                 @RequestHeader String requestId);
}
