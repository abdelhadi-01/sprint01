package org.example.spring01.entities.cas3;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

//@Entity
public class Order2 {
    @Id
    private Long orderId;
    private Date createdAt;  // camelCase

    @OneToMany(mappedBy = "order2")
    private List<Order_Details> orderDetails = new ArrayList<>();  // camelCase
}