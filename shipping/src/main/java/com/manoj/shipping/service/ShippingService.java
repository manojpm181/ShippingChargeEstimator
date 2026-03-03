package com.manoj.shipping.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.manoj.shipping.dto.ShippingResponse;
import com.manoj.shipping.entity.Customer;
import com.manoj.shipping.entity.Seller;
import com.manoj.shipping.entity.Warehouse;
import com.manoj.shipping.exception.ResourceNotFoundException;
import com.manoj.shipping.repository.CustomerRepository;
import com.manoj.shipping.repository.ProductRepository;
import com.manoj.shipping.repository.SellerRepository;
import com.manoj.shipping.repository.WarehouseRepository;
import com.manoj.shipping.util.DistanceUtil;

@Service
public class ShippingService {

    private final SellerRepository sellerRepo;
    private final WarehouseRepository warehouseRepo;
    private final CustomerRepository customerRepo;
    private final ProductRepository productRepo;

    public ShippingService(SellerRepository sellerRepo,
                           WarehouseRepository warehouseRepo,
                           CustomerRepository customerRepo,
                           ProductRepository productRepo) {
        this.sellerRepo = sellerRepo;
        this.warehouseRepo = warehouseRepo;
        this.customerRepo = customerRepo;
        this.productRepo = productRepo;
    }

    // 1️⃣ Find nearest warehouse to seller
    public Warehouse getNearestWarehouse(Long sellerId) {

        Seller seller = sellerRepo.findById(sellerId)
                .orElseThrow(() -> new ResourceNotFoundException("Seller not found"));

        List<Warehouse> warehouses = warehouseRepo.findAll();

        if (warehouses.isEmpty()) {
            throw new ResourceNotFoundException("No warehouses available");
        }

        Warehouse nearest = null;
        double minDistance = Double.MAX_VALUE;

        for (Warehouse w : warehouses) {
            double distance = DistanceUtil.calculateDistance(
                    seller.getLatitude(), seller.getLongitude(),
                    w.getLatitude(), w.getLongitude());

            if (distance < minDistance) {
                minDistance = distance;
                nearest = w;
            }
        }

        return nearest;
    }

    // 2️⃣ Calculate shipping charge
    public double calculateShipping(Long warehouseId,
                                    Long customerId,
                                    String deliverySpeed,
                                    double weight) {

        Warehouse warehouse = warehouseRepo.findById(warehouseId)
                .orElseThrow(() -> new ResourceNotFoundException("Warehouse not found"));

        Customer customer = customerRepo.findById(customerId)
                .orElseThrow(() -> new ResourceNotFoundException("Customer not found"));

        double distance = DistanceUtil.calculateDistance(
                warehouse.getLatitude(), warehouse.getLongitude(),
                customer.getLatitude(), customer.getLongitude());

        double rate;

        if (distance >= 500) {
            rate = 1;
        } else if (distance >= 100) {
            rate = 2;
        } else {
            rate = 3;
        }

        double shippingCharge = distance * rate * weight;

        if ("express".equalsIgnoreCase(deliverySpeed)) {
            shippingCharge += (1.2 * weight);
        }

        return 10 + shippingCharge; // base charge
    }

    // 3️⃣ Calculate shipping directly using seller
    public ShippingResponse calculateForSeller(
            Long sellerId,
            Long customerId,
            String deliverySpeed) {

        Warehouse nearest = getNearestWarehouse(sellerId);

        // Assume 0.5 kg for now (can enhance later using product weight)
        double weight = 0.5;

        double charge = calculateShipping(
                nearest.getId(),
                customerId,
                deliverySpeed,
                weight
        );

        return new ShippingResponse(
                charge,
                new ShippingResponse.WarehouseInfo(
                        nearest.getId(),
                        nearest.getLatitude(),
                        nearest.getLongitude()
                )
        );
    }
}