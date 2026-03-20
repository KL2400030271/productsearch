package com.example.productsearch;

import com.example.productsearch.entity.Product;
import com.example.productsearch.repository.ProductRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.*;

@Configuration
public class DataLoader {

    @Bean
    CommandLineRunner loadData(ProductRepository repo) {
        return args -> {
            repo.save(new Product("iPhone", "Electronics", 80000));
            repo.save(new Product("Laptop", "Electronics", 60000));
            repo.save(new Product("Shoes", "Footwear", 3000));
            repo.save(new Product("Shirt", "Clothing", 1500));
        };
    }
}