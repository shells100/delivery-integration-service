package com.example.deliveryapi.service;

import com.example.deliveryapi.model.DeliveryRequest;
import com.example.deliveryapi.model.DeliveryResponse;
import org.springframework.stereotype.Service;

@Service
public class DeliveryService {
    public DeliveryResponse process(DeliveryRequest req) {
        return new DeliveryResponse(
                req.distanceKm(),
                req.weightKg(),
                200 + 10 * req.distanceKm() + 50 * req.weightKg()
        );
    }
}
