package com.example.productserviceproject.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.*;
import org.hibernate.annotations.Columns;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.sql.Timestamp;

@Entity
@NoArgsConstructor
@Builder
@AllArgsConstructor
@Table(uniqueConstraints = @UniqueConstraint(columnNames = {"brand", "model"}))
public class Product {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Getter
    @Column(updatable = false)
    private long id;
    @Getter @Setter @NotBlank @NotNull
    private String brand;
    @Getter @Setter @NotBlank @NotNull
    private String model;
    @Getter @Setter
    private Double price;
    @Getter @Setter @NotNull
    private Integer quantity;
    @Version
    private int version;
    @CreationTimestamp
    @Column(updatable = false)
    private Timestamp createdAt;
    @UpdateTimestamp
    private Timestamp updatedAt;

}