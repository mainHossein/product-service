package com.example.productserviceproject.model;

import jakarta.persistence.Embeddable;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@Embeddable
public class ProductDtoPost {
    private String brand;
    private String model;
    private Double price;
    private Integer quantity;
}