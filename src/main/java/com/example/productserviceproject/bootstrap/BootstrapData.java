package com.example.productserviceproject.bootstrap;

import com.example.productserviceproject.entity.Product;
import com.example.productserviceproject.repository.ProductRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import org.springframework.util.ResourceUtils;

import java.io.File;
import java.io.FileNotFoundException;
import java.time.LocalTime;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;

@Component
@RequiredArgsConstructor
public class BootstrapData implements CommandLineRunner {
    private final ProductRepository productRepository;
    private final ProductCsvService productCsvService;

    @Override
    public void run(String... args) throws Exception {
        if (productRepository.count() == 0) {
            LocalTime start = LocalTime.now();
            loadData();
            System.out.println("Started at: " + start);
            System.out.println("Ended at: " + LocalTime.now());
        }
    }
    private void loadData() throws FileNotFoundException {
        AtomicInteger count = new AtomicInteger();
        File file = ResourceUtils.getFile("src/main/resources/laptop_products.csv");
        List<ProductCsvRecord> records = productCsvService.convertToCsv(file);
        records.forEach(record -> {
            productRepository.save(Product.builder()
                    .brand(record.getBrand())
                    .model(record.getModel())
                    .price(record.getPrice())
                    .inventory(record.getQuantity())
                    .build());
            System.out.println(count.incrementAndGet() + " products added...");
        });
    }
}

