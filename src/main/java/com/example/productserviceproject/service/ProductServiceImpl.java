package com.example.productserviceproject.service;

import com.example.productserviceproject.entity.Product;
import com.example.productserviceproject.model.Mapper;
import com.example.productserviceproject.model.ProductDtoGet;
import com.example.productserviceproject.model.ProductDtoPost;
import com.example.productserviceproject.model.ProductDtoUpdate;
import com.example.productserviceproject.repository.ProductRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Objects;

@Service
@RequiredArgsConstructor
public class ProductServiceImpl implements ProductService {
    private final ProductRepository productRepository;
    private final Mapper mapper = new Mapper();

    @Override
    public ProductDtoGet getProduct(long productId) {
        return mapper.productToDtoGet(Objects.requireNonNull(productRepository.findById(productId).orElse(null)));
    }

    @Override
    public ProductDtoGet postProduct(ProductDtoPost productDtoPost) {
        return mapper.productToDtoGet(productRepository.save(mapper.dtoPostToProduct(productDtoPost)));
    }

    @Transactional
    @Override
    public ProductDtoGet putProduct(long productId, ProductDtoUpdate productDtoUpdate) {
        Product product = productRepository.getReferenceById(productId);
        product.setBrand(productDtoUpdate.getBrand());
        product.setModel(productDtoUpdate.getModel());
        product.setPrice(productDtoUpdate.getPrice());
        return mapper.productToDtoGet(productRepository.save(product));
    }

    @Transactional
    @Override
    public ProductDtoGet patchProduct(long productId, ProductDtoUpdate productDtoUpdate) {
        Product product = productRepository.getReferenceById(productId);
        if (productDtoUpdate.getBrand() != null) {
            product.setBrand(productDtoUpdate.getBrand());
        }
        if (productDtoUpdate.getModel() != null) {
            product.setModel(productDtoUpdate.getModel());
        }
        if (productDtoUpdate.getPrice() != null) {
            product.setPrice(productDtoUpdate.getPrice());
        }
        return mapper.productToDtoGet(productRepository.save(product));
    }

    @Override
    public void deleteProduct(long productId) {
        productRepository.deleteById(productId);
    }

    @Transactional
    @Override
    public void increaseInventory(long productId, int quantity) {
        Product product = productRepository.getReferenceById(productId);
        product.setInventory(product.getInventory() + quantity);
        productRepository.save(product);
    }

    @Transactional
    @Override
    public void decreaseInventory(long productId, int quantity) {
        Product product = productRepository.getReferenceById(productId);
        product.setInventory(product.getInventory() - quantity);
        productRepository.save(product);
    }

    @Override
    public boolean idExists(long productId) {
        return productRepository.existsById(productId);
    }

    @Transactional
    @Override
    public boolean inventoryExists(long productId, int quantity) {
        return productRepository.getReferenceById(productId).getInventory() >= quantity;
    }
}
