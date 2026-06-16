package com.example.Springmultitable1.Entity;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Table(name="Orders")
public class Orders {
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE)
    private Long oid;
    private Integer quantity;
    @ManyToOne  //multiple  orders for same or one customer
    @JoinColumn(name = "cid")
    private Customer customer;
    @ManyToOne  //multiple  orders for same or one product
    @JoinColumn(name = "pid")
    private Product product;
}
