package com.example.productserviceproject.model;

import jakarta.persistence.Embeddable;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@Embeddable
public class ProductDtoUpdate {
    private String brand;
    private String model;
    @Min(value = 0, message = "price must be a non-negative value")
    private Double price;
}