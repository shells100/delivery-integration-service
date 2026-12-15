package com.example.orderapi.proxy;

import com.example.orderapi.model.OrderRequest;
import com.example.orderapi.model.OrderResponse;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.service.annotation.HttpExchange;
import org.springframework.web.service.annotation.PostExchange;

public interface DeliveryHttpService {
    @PostExchange("/delivery/quote")
    public OrderResponse process(@RequestBody OrderRequest req,
                                 @RequestHeader String requestId);
}
