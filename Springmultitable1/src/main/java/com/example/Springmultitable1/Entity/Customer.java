package com.example.Springmultitable1.Entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data  //annotation data used for lombok load getter setter method
@AllArgsConstructor //for taking all arguments by lombok
@NoArgsConstructor //for no arguments
@Entity
@Table(name="Customer")
public class Customer {
    @Id
    @GeneratedValue(strategy=GenerationType.SEQUENCE)
    private Long cid;
    private String name;
    private String email;
    private String address;
}
