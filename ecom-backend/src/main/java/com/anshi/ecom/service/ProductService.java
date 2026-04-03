package com.anshi.ecom.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.anshi.ecom.model.Product;
import com.anshi.ecom.repository.ProductRepo;

@Service
public class ProductService {

    @Autowired
    private ProductRepo repo;
    public List<Product> getAllProducts() {
        return repo.findAll();
    }
    public Product getProductById(int id) {
        return repo.findById(id).orElse(null);
    }
    public Product addProduct(Product product, MultipartFile imageFile) {
        try {
            product.setImageName(imageFile.getOriginalFilename());
            product.setImageType(imageFile.getContentType());
            product.setImageData(imageFile.getBytes());
            return repo.save(product);
        } catch (Exception e) {
            throw new RuntimeException("Failed to save product with image", e);
        }
    }
    public Product updateProduct(int id,Product product, MultipartFile imageFile) {
        try {
            product.setImageName(imageFile.getOriginalFilename());
            product.setImageType(imageFile.getContentType());
            product.setImageData(imageFile.getBytes());
            return repo.save(product);
        } catch (Exception e) {
            throw new RuntimeException("Failed to update product with image", e);
        }
    }
    public void deleteProduct(int id) {
        repo.deleteById(id);
    }
    public List<Product> searchProducts(String keyword) {
        return repo.searchProducts(keyword);
    }

}