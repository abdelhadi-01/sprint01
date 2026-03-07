package org.example.spring01.entities.cas8;

import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;

@Entity
@Table(name="Car")
public class Car extends Vehicule {
    private String nbplace;
}
