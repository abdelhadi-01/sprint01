package org.example.spring01.entities.cas4;

import jakarta.persistence.*;

//@Entity
public class Vehicle {
    @Id
    private int id;
    private Boolean isOccupied;
    @OneToOne
    @JoinColumn(name = "Parking_spot_id")
    private ParkingSpot parkingSpot;
}
