package com.example.Springmultitable1.Service;

import com.example.Springmultitable1.Entity.Customer;
import com.example.Springmultitable1.Entity.Orders;
import com.example.Springmultitable1.Entity.Product;
import com.example.Springmultitable1.Repo.CustomerRepo;
import com.example.Springmultitable1.Repo.OrdersRepo;
import com.example.Springmultitable1.Repo.ProductRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.List;

@Service
public class OrdersService {
    @Autowired
    OrdersRepo ordersRepo;
    @Autowired
    CustomerRepo customerRepo;
    @Autowired
    ProductRepo productRepo;

    public Orders insert(Orders orders) {
       Customer customer= customerRepo.findById(1L).orElse(null);
        Product product=productRepo.findById(1L).orElse(null);
        orders.setCustomer(customer);
        orders.setProduct(product);
        return ordersRepo.save(orders);
    }


    public Orders fetch(Long id) {
        return ordersRepo.findById(id).orElse(null);
    }

    public List<Orders> fetchAll() {
        return ordersRepo.findAll();
    }

    public Orders update(Long oid, Orders orders1) {
        Orders o =ordersRepo.findById(oid).orElse(null);
        o.setQuantity(orders1.getQuantity());
        return ordersRepo.save(o);
    }

    public String deletebyid(Long id) {
        productRepo.deleteById(id);
        return "Data deleted Successfully";
    }
}
