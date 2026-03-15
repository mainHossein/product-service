package com.example.productserviceproject.service;

import com.example.productserviceproject.model.ProductDtoGet;
import com.example.productserviceproject.model.ProductDtoPost;
import com.example.productserviceproject.model.ProductDtoUpdate;
import org.springframework.stereotype.Service;

@Service
public interface ProductService {
    ProductDtoGet getProduct(long productId);

    ProductDtoGet postProduct(ProductDtoPost productDtoPost);

    ProductDtoGet putProduct(long productId, ProductDtoUpdate productDtoUpdate);

    ProductDtoGet patchProduct(long productId, ProductDtoUpdate productDtoUpdate);

    void deleteProduct(long productId);

    void increaseInventory(long productId, int quantity);

    void decreaseInventory(long productId, int quantity);

    boolean idExists(long productId);

    boolean inventoryExists(long productId, int quantity);
}
