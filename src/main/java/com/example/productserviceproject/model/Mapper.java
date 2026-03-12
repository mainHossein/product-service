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
        product.setQuantity(dtoPost.getQuantity());
        return product;
    }
//    public ProductDtoPost productToDtoPost(Product product) {
//        ProductDtoPost productDtoPost =new ProductDtoPost();
//        productDtoPost.setModel(product.getModel());
//        productDtoPost.setBrand(product.getBrand());
//        productDtoPost.setPrice(product.getPrice());
//        productDtoPost.setQuantity(product.getQuantity());
//        return productDtoPost;
//    }
//    public ProductDtoUpdate productToDtoUpdate(Product product) {
//        ProductDtoUpdate productDtoUpdate = new ProductDtoUpdate();
//        productDtoUpdate.setBrand(product.getBrand());
//        productDtoUpdate.setModel(product.getModel());
//        productDtoUpdate.setPrice(product.getPrice());
//        return productDtoUpdate;
//    }
//
//    public ProductDtoGet productDtoPostToGet(ProductDtoPost productDtoPost) {
//        ProductDtoGet productDtoGet = new ProductDtoGet();
//        productDtoGet.setBrand(productDtoPost.getBrand());
//        productDtoGet.setModel(productDtoPost.getModel());
//        productDtoGet.setPrice(productDtoPost.getPrice());
//        return productDtoGet;
//    }
//
//    public ProductDtoGet productDtoUpdateToGet(ProductDtoUpdate productDtoUpdate) {
//        ProductDtoGet productDtoGet = new ProductDtoGet();
//        productDtoGet.setBrand(productDtoUpdate.getBrand());
//        productDtoGet.setModel(productDtoUpdate.getModel());
//        productDtoGet.setPrice(productDtoUpdate.getPrice());
//        return productDtoGet;
//    }
}
