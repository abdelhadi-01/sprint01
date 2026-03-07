package org.example.spring01.entities.cas1;

import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import org.springframework.data.util.Lazy;

import java.util.ArrayList;
import java.util.List;

//@Entity
public class Category {
    @Id
    private Long id;
    private String category;
    @OneToMany(mappedBy = "category",fetch = FetchType.LAZY)
    private List<Product> products = new ArrayList<>();
}
