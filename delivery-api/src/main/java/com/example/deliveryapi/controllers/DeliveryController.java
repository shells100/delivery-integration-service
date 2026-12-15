package com.example.deliveryapi.controllers;

import com.example.deliveryapi.model.DeliveryRequest;
import com.example.deliveryapi.model.DeliveryResponse;
import com.example.deliveryapi.service.DeliveryService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RestController;

import java.util.logging.Logger;

@RestController
public class DeliveryController {
    private final Logger logger = Logger.getLogger(this.getClass().getName());
    private final DeliveryService service;

    public DeliveryController(DeliveryService service) {
        this.service = service;
    }

    @PostMapping("/delivery/quote")
    public ResponseEntity<DeliveryResponse> quote(@RequestBody DeliveryRequest req,
                                                  @RequestHeader String requestId) {
        logger.info(requestId);
        return ResponseEntity.ok(service.process(req));
    }
}
