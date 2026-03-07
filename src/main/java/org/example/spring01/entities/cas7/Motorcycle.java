package org.example.spring01.entities.cas7;

import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;

//@Entity
@DiscriminatorValue("MotoCycle")
public class Motorcycle extends Vehicule {

    private String nbcylinders;

}
