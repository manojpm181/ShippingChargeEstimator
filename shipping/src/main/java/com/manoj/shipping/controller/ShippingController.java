package com.manoj.shipping.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.manoj.shipping.dto.ShippingRequest;
import com.manoj.shipping.dto.ShippingResponse;
import com.manoj.shipping.entity.Warehouse;
import com.manoj.shipping.service.ShippingService;

@RestController
@RequestMapping("/api/v1")
public class ShippingController {

    private final ShippingService service;

    public ShippingController(ShippingService service) {
        this.service = service;
    }

    // API 1️⃣ - Find nearest warehouse
    @GetMapping("/warehouse/nearest")
    public Warehouse getNearest(@RequestParam Long sellerId) {
        return service.getNearestWarehouse(sellerId);
    }

    // API 2️⃣ - Calculate shipping (manual warehouse)
    @GetMapping("/shipping-charge")
    public double getShippingCharge(
            @RequestParam Long warehouseId,
            @RequestParam Long customerId,
            @RequestParam String deliverySpeed,
            @RequestParam double weight) {

        return service.calculateShipping(
                warehouseId,
                customerId,
                deliverySpeed,
                weight
        );
    }

    // API 3️⃣ - Smart shipping (auto warehouse selection)
    @PostMapping("/shipping-charge/calculate")
    public ShippingResponse calculate(
            @RequestBody ShippingRequest request) {

        return service.calculateForSeller(
                request.getSellerId(),
                request.getCustomerId(),
                request.getDeliverySpeed()
        );
    }
}