package com.example.Springmultitable1.Service;

import com.example.Springmultitable1.Entity.Customer;
import com.example.Springmultitable1.Repo.CustomerRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CustomerService {

    @Autowired
    CustomerRepo customerRepo;

    public List<Customer> getcustomerdetails() {
        return customerRepo.findAll();
    }

    public Customer customerdetailsbyid(Long id) {
        return customerRepo.findById(id).orElse(null);
    }

    public Customer insertdata(Customer customer) {
        return customerRepo.save(customer);
    }

    public Customer updatecustomer(Long id, Customer customer1) {
        Customer r=customerRepo.findById(id).orElse(null);
        r.setName(customer1.getName());
        r.setAddress(customer1.getAddress());
        return customerRepo.save(r);
    }

    public String deletecustomer(Long id) {
        customerRepo.deleteById(id);
        return "Deleted data successfully";
    }
}
