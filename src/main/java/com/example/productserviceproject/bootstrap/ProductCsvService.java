package com.example.productserviceproject.bootstrap;

import org.springframework.stereotype.Service;

import java.io.File;
import java.util.List;

@Service
public interface ProductCsvService {
    List<ProductCsvRecord> convertToCsv(File csvFile);
}
