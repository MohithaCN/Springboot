package com.example.Springmultitable1.Controller;
import com.example.Springmultitable1.Entity.Orders;
import com.example.Springmultitable1.Repo.CustomerRepo;
import com.example.Springmultitable1.Repo.ProductRepo;
import com.example.Springmultitable1.Service.OrdersService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/Oders")
public class OrdersController {
    @Autowired
    OrdersService ordersService;
    @Autowired
    CustomerRepo customerRepo;
    @Autowired
    ProductRepo productRepo;
    @GetMapping("/fetch/{id}")
    public Orders fetch(@PathVariable Long id){
        return ordersService.fetch(id);
    }
    @GetMapping("/fetch")
    public List<Orders> fetchAll()
    {
        return ordersService.fetchAll();
    }
    @PostMapping("/insert")
    public Orders insert(@RequestBody Orders orders){
        return ordersService.insert(orders);
    }
    @PutMapping("/update/{id}")
    public Orders update(@PathVariable Long id,@RequestBody Orders orders1){
        return ordersService.update(id,orders1);
    }

    @DeleteMapping("/del/{id}")
    public String deletebyid(@PathVariable Long id){
        return ordersService.deletebyid(id);
    }
}
