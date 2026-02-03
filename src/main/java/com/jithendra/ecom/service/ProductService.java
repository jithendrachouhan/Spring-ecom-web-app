package com.jithendra.ecom.service;

import java.io.IOException;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.jithendra.ecom.model.Product;
import com.jithendra.ecom.repository.ProductRepo;

@Service
public class ProductService {

    @Autowired
    private ProductRepo repo;

    public List<Product> getProducts() {
        return repo.findAll();
    }

    public Product addProduct(Product product, MultipartFile imageData) throws IOException {  
        product.setImageName(imageData.getOriginalFilename());
        product.setImageType(imageData.getContentType());
        product.setImageData(imageData.getBytes());   
        return repo.save(product);
    }

    public Product getProductById(int id) {
        return repo.findById(id).orElse(null);
    }

    public Product updateProduct(Integer id, Product updatedProduct, MultipartFile imageFile) throws IOException {
        updatedProduct.setImageName(imageFile.getOriginalFilename());
        updatedProduct.setImageType(imageFile.getContentType());
        updatedProduct.setImageData(imageFile.getBytes());
        return repo.save(updatedProduct);
    }

    public String deleteProductById(int id) {
        repo.deleteById(id);
        return "Product deleted successfully";
    }

    public List<Product> searchProducts(String keyword) {
        return repo.findByKeyword(keyword);
    }

}
