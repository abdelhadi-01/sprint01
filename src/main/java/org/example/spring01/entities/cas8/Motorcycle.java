package org.example.spring01.entities.cas8;

import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;

@Entity
@Table(name="Motorcycle")
public class Motorcycle extends Vehicule {

    private String nbcylinders;

}
