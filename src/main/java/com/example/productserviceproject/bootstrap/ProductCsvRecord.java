package com.example.productserviceproject.bootstrap;

import com.opencsv.bean.CsvBindByName;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ProductCsvRecord {
    @CsvBindByName
    private String brand;
    @CsvBindByName
    private String model;
    @CsvBindByName
    private Double price;
    @CsvBindByName
    private Integer quantity;
}
