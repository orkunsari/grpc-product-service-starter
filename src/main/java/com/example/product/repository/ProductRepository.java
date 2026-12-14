package com.example.product.repository;

import com.example.product.Product;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

public class ProductRepository {
    private final List<Product> products = new ArrayList<>();

    public ProductRepository() {
        products.add(Product.newBuilder()
                .setProductId(101)
                .setName("Mechanical Keyboard")
                .setDescription("Compact 75% hot-swappable mechanical keyboard")
                .setPrice(129.99)
                .setAvailable(true)
                .setCategory("Electronics")
                .setRating(4.8f)
                .build());

        products.add(Product.newBuilder()
                .setProductId(102)
                .setName("Clean Architecture")
                .setDescription("A Craftsman's Guide to Software Structure and Design")
                .setPrice(34.50)
                .setAvailable(true)
                .setCategory("Books")
                .setRating(4.9f)
                .build());

        products.add(Product.newBuilder()
                .setProductId(103)
                .setName("Smart Desk Lamp")
                .setDescription("Adjustable color temperature LED desk lamp")
                .setPrice(49.00)
                .setAvailable(false)
                .setCategory("Home")
                .setRating(4.3f)
                .build());

        products.add(Product.newBuilder()
                .setProductId(104)
                .setName("USB-C Hub 7-in-1")
                .setDescription("Multiport adapter with HDMI, Ethernet, and PD")
                .setPrice(39.90)
                .setAvailable(true)
                .setCategory("Accessories")
                .setRating(4.6f)
                .build());

        products.add(Product.newBuilder()
                .setProductId(105)
                .setName("Wireless Noise-Cancelling Headphones")
                .setDescription("Over-ear Bluetooth headphones with 30h battery")
                .setPrice(249.00)
                .setAvailable(true)
                .setCategory("Electronics")
                .setRating(4.7f)
                .build());

        products.add(Product.newBuilder()
                .setProductId(106)
                .setName("Designing Data-Intensive Applications")
                .setDescription("The Big Ideas Behind Reliable, Scalable Systems")
                .setPrice(45.00)
                .setAvailable(false)
                .setCategory("Books")
                .setRating(5.0f)
                .build());

        products.add(Product.newBuilder()
                .setProductId(107)
                .setName("Insulated Stainless Steel Flask")
                .setDescription("750ml double-wall vacuum insulated thermos")
                .setPrice(28.50)
                .setAvailable(true)
                .setCategory("Home")
                .setRating(4.5f)
                .build());

        products.add(Product.newBuilder()
                .setProductId(108)
                .setName("Braided Kevlar USB-C Cable")
                .setDescription("2m 100W fast charging data cable")
                .setPrice(18.00)
                .setAvailable(true)
                .setCategory("Accessories")
                .setRating(4.4f)
                .build());
    }

    public Optional<Product> findById(int productId) {
        return products.stream()
                .filter(p -> p.getProductId() == productId)
                .findFirst();
    }

    public List<Product> findAll() {
        return Collections.unmodifiableList(products);
    }

    public List<Product> findAvailable() {
        return products.stream()
                .filter(Product::getAvailable)
                .collect(Collectors.toList());
    }
}