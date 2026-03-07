package org.example.spring01.entities.cas5;

import jakarta.persistence.*;

//@Entity
@DiscriminatorValue("Car")
public class Car extends Vehicule{
    private String nbplace;
}
