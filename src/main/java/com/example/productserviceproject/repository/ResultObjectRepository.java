package com.example.productserviceproject.repository;

import com.example.productserviceproject.entity.ResultObject;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface ResultObjectRepository extends JpaRepository<ResultObject, UUID> {
}
