package org.example.spring01.entities.cas3;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;

//@Entity
public class Order_Details {
    @Id
    private Long orderId;
    private Double quantity;  // Renommez aussi en camelCase (optionnel mais recommandé)

    @ManyToOne
    @JoinColumn
    private Product product;  // Changé de "Product" à "product" (p minuscule)

    @ManyToOne
    @JoinColumn
    private Order2 order2;
}