package org.example.spring01.entities.cas8;

import jakarta.persistence.*;

@Entity
@Inheritance(strategy = InheritanceType.TABLE_PER_CLASS)

public abstract class Vehicule {
    @Id
    private Long id;
    private String Brand;
}
