package org.example.spring01.entities.cas5;

import jakarta.persistence.*;

//@Entity
@Inheritance(strategy = InheritanceType.SINGLE_TABLE)
@DiscriminatorColumn(name ="Vehicule_Type")
public abstract class Vehicule {
    @Id
    private Long id;
    private String Brand;
}
