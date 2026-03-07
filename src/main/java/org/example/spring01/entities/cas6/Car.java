package org.example.spring01.entities.cas6;

import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;

//@Entity
@DiscriminatorValue("Car")
public class Car extends Vehicule {
    private String nbplace;
}
