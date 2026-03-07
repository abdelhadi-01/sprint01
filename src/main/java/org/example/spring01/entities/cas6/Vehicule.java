package org.example.spring01.entities.cas6;

import jakarta.persistence.*;

//@Entity
@Inheritance(strategy = InheritanceType.JOINED)
@DiscriminatorColumn(name ="Vehicule_Type")
public abstract class Vehicule {
    @Id
    private Long id;
    private String Brand;
}
