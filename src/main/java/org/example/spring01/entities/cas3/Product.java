package org.example.spring01.entities.cas3;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import java.util.ArrayList;
import java.util.List;

//@Entity
public class Product {
    @Id
    private Long id;
    private String name;
    private String description;
    private double price;

    @OneToMany(mappedBy = "product")  // Maintenant ça correspond !
    private List<Order_Details> orderDetails = new ArrayList<>();  // camelCase
}