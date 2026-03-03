package com.manoj.shipping.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class ShippingResponse {

    private double shippingCharge;
    private WarehouseInfo nearestWarehouse;

    @Data
    @AllArgsConstructor
    public static class WarehouseInfo {
        private Long warehouseId;
        private double latitude;
        private double longitude;
    }
}