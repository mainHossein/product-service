package com.example.productserviceproject.model;

import com.example.productserviceproject.entity.Product;

public class Mapper {
    public ProductDtoGet productToDtoGet(Product product) {
        ProductDtoGet productDtoGet =new ProductDtoGet();
        productDtoGet.setId(product.getId());
        productDtoGet.setModel(product.getModel());
        productDtoGet.setBrand(product.getBrand());
        productDtoGet.setPrice(product.getPrice());
        return productDtoGet;
    }
    public Product dtoPostToProduct(ProductDtoPost dtoPost) {
        Product product = new Product();
        product.setBrand(dtoPost.getBrand());
        product.setModel(dtoPost.getModel());
        product.setPrice(dtoPost.getPrice());
        product.setInventory(dtoPost.getInventory());
        return product;
    }
}
