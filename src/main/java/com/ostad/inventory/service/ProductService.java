package com.ostad.inventory.service;

import com.ostad.inventory.entity.Product;
import com.ostad.inventory.exception.ProductNotFoundException;
import com.ostad.inventory.repository.ProductRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductService {

    private static final Logger log = LoggerFactory.getLogger(ProductService.class);

    private final ProductRepository productRepository;

    public ProductService(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    public Product createProduct(Product product) {
        log.info("Creating new product with SKU: {}", product.getSku());
        return productRepository.save(product);
    }

    public List<Product> getAllProducts() {
        log.info("Fetching all products");
        return productRepository.findAll();
    }

    public Product getProductById(Long id) {
        log.info("Fetching product with id: {}", id);
        return productRepository.findById(id)
                .orElseThrow(() -> {
                    log.warn("Product with id {} not found", id);
                    return new ProductNotFoundException("Product not found with id: " + id);
                });
    }

    public Product updateProduct(Long id, Product updatedProduct) {
        log.info("Updating product with id: {}", id);

        Product existing = getProductById(id);

        existing.setName(updatedProduct.getName());
        existing.setDescription(updatedProduct.getDescription());
        existing.setSku(updatedProduct.getSku());
        existing.setPrice(updatedProduct.getPrice());
        existing.setQuantity(updatedProduct.getQuantity());
        existing.setStatus(updatedProduct.getStatus());

        Product saved = productRepository.save(existing);
        log.info("Product updated successfully with id: {}", saved.getId());
        return saved;
    }

    public void deleteProduct(Long id) {
        log.info("Deleting product with id: {}", id);
        Product existing = getProductById(id);
        productRepository.delete(existing);
        log.info("Product deleted successfully with id: {}", id);
    }
}
