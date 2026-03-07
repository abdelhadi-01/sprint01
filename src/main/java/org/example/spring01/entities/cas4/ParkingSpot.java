package org.example.spring01.entities.cas4;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;

//@Entity
public class ParkingSpot {
    @Id
    private Long id;
    private String Brand;

}
