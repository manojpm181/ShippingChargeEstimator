package com.manoj.shipping.dto;

import lombok.Data;

@Data
public class ShippingRequest {

    private Long sellerId;
    private Long customerId;
    private String deliverySpeed;
}