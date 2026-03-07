package org.example.spring01.entities.cas1;


import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.Entity;
import jakarta.persistence.ManyToOne;

//@Entity
public class Product {
    @Id
    private Long id;
    private String product;
    @ManyToOne
    private Category category;
}
