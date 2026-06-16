package com.example.Springmultitable1.Service;

import com.example.Springmultitable1.Entity.Product;
import com.example.Springmultitable1.Repo.ProductRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductService {
    @Autowired
    ProductRepo productRepo;

    public List<Product> productdetails() {
        return productRepo.findAll();
    }

    public Product Byid(Long id) {
        return productRepo.findById(id).orElse(null);
    }

    public Product updatebyid(Long id, Product product1) {
        Product p = productRepo.findById(id).orElse(null);
        p.setCategory(product1.getCategory());
        p.setPrice(product1.getPrice());
        p.setName(product1.getName());
        return productRepo.save(p);
    }

    public String delbyid(Long id) {
        productRepo.deleteById(id);
        return "Data deleted Successfully";
    }

    public Product insertdata(Product product) {
        return productRepo.save(product);
    }
}
