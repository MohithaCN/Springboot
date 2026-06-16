package com.example.Springmultitable1.Controller;

import com.example.Springmultitable1.Entity.Customer;
import com.example.Springmultitable1.Service.CustomerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/cus")
public class CustomerController {

    @Autowired
    CustomerService customerService;

    @GetMapping("/fetch")
    public List<Customer> getcustomerdetails() {

        return customerService.getcustomerdetails();
    }
    @GetMapping("fetch/{id}")
    public Customer customerdetailsbyid(@PathVariable Long id){

        return customerService.customerdetailsbyid(id);
    }
    @PostMapping("/insert")
    public Customer customerinsert(@RequestBody  Customer customer){

        return customerService.insertdata(customer);
    }
    @PutMapping("/update/{id}")
    public Customer updatecustomer(@PathVariable Long id,@RequestBody Customer customer1){ //employee1 means obj for this method
        return customerService.updatecustomer(id,customer1);
    }
    @DeleteMapping("/delete/{id}")
    public String deletecustomer(@PathVariable Long id)
    {
        return customerService.deletecustomer(id);
    }
}


