package com.example.Springmultitable1;
import com.example.Springmultitable1.Entity.Customer;
import com.example.Springmultitable1.Entity.Orders;
import com.example.Springmultitable1.Entity.Product;
import com.example.Springmultitable1.Repo.CustomerRepo;
import com.example.Springmultitable1.Repo.OrdersRepo;
import com.example.Springmultitable1.Repo.ProductRepo;
import org.apache.catalina.Server;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;


@SpringBootApplication
public class Springmultitable1Application implements CommandLineRunner {

	public static void main(String[] args) {

		SpringApplication.run(Springmultitable1Application.class, args);
	}
    @Autowired
	CustomerRepo customerRepo;

	@Autowired
	ProductRepo productRepo;

	@Autowired
	OrdersRepo ordersRepo;

	@Override
	public void run(String... args) throws Exception {
		/*Customer cus = new Customer();
		cus.setEmail("chandutm@gmail.com");
		cus.setAddress("Manglore");
		cus.setName("Chandana");
		customerRepo.save(cus);*/

		/*Product pro =new Product();
		pro.setName("Lipstik");
		pro.setCategory("Cosmetics");
		pro.setPrice(150L);
		productRepo.save(pro);*/

		/*Orders ord = new Orders();
		ord.setQuantity(3);
		ordersRepo.save(ord);*/

	}
}
