package org.example.spring01.entities.cas7;

import jakarta.persistence.*;

//@MappedSuperclass
public abstract class Vehicule {
    @Id
    private Long id;
    private String Brand;
}
