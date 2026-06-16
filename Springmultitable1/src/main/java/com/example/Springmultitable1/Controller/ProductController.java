package com.example.Springmultitable1.Controller;

import com.example.Springmultitable1.Entity.Product;
import com.example.Springmultitable1.Service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/pro")
public class ProductController {

    @Autowired
    ProductService productService;

    @GetMapping("/fetch")
    public List<Product> productdetails() {
        return productService.productdetails();
    }

    @GetMapping("/fetch/{id}")
    public Product Byid(@PathVariable Long id) {
        return productService.Byid(id);
    }

    @PostMapping("/insert")
    public Product insertbyid(@RequestBody Product product) {
        return productService.insertdata(product);
    }

    @PutMapping("/update/{id}")
    public Product updatebyid(@PathVariable Long id, @RequestBody Product product1) {
        return productService.updatebyid(id, product1);
    }

    @DeleteMapping("/delete/{id}")
    public String delbyid(@PathVariable Long id) {
        return productService.delbyid(id);
    }
}