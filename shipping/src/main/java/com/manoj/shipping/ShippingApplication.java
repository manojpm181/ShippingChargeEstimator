package com.manoj.shipping;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import com.manoj.shipping.entity.Customer;
import com.manoj.shipping.entity.Product;
import com.manoj.shipping.entity.Seller;
import com.manoj.shipping.entity.Warehouse;
import com.manoj.shipping.repository.CustomerRepository;
import com.manoj.shipping.repository.ProductRepository;
import com.manoj.shipping.repository.SellerRepository;
import com.manoj.shipping.repository.WarehouseRepository;

@SpringBootApplication
public class ShippingApplication {

    public static void main(String[] args) {
        SpringApplication.run(ShippingApplication.class, args);
    }

    @Bean
    CommandLineRunner loadData(CustomerRepository customerRepo,
                               SellerRepository sellerRepo,
                               ProductRepository productRepo,
                               WarehouseRepository warehouseRepo) {

        return args -> {

            // Customer
            Customer customer = new Customer();
            customer.setName("Shree Kirana Store");
            customer.setPhone("9847000000");
            customer.setLatitude(11.232);
            customer.setLongitude(23.445495);
            customerRepo.save(customer);

            // Seller
            Seller seller = new Seller();
            seller.setName("Nestle Seller");
            seller.setLatitude(12.5);
            seller.setLongitude(25.3);
            sellerRepo.save(seller);

            // Product
            Product product = new Product();
            product.setName("Maggie 500g");
            product.setPrice(10);
            product.setWeight(0.5);
            product.setSeller(seller);
            productRepo.save(product);

            // Warehouse 1
            Warehouse w1 = new Warehouse();
            w1.setName("BLR_Warehouse");
            w1.setLatitude(12.99999);
            w1.setLongitude(37.923273);
            warehouseRepo.save(w1);

            // Warehouse 2
            Warehouse w2 = new Warehouse();
            w2.setName("MUMB_Warehouse");
            w2.setLatitude(11.99999);
            w2.setLongitude(27.923273);
            warehouseRepo.save(w2);
        };
    }
}