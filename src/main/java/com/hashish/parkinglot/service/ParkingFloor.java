package com.hashish.parkinglot.service;

import com.hashish.parkinglot.model.ParkingSpot;
import com.hashish.parkinglot.model.SpotType;
import com.hashish.parkinglot.model.Vehicle;
import java.util.List;
import java.util.Optional;

public class ParkingFloor {
    private final int id;
    private final List<ParkingSpot> mSpots;

    public ParkingFloor(int id, List<ParkingSpot> spots) {
        this.id = id;
        mSpots = List.copyOf(spots);
    }

    public int getId() { return id; }

    public Optional<ParkingSpot> findSpot(Vehicle vehicle) {
        for (SpotType type : vehicle.type().compatibleSpots()) {
            for (ParkingSpot spot : mSpots) {
                if (spot.getType() == type && spot.isFree()) {
                    return Optional.of(spot);
                }
            }
        }
        return Optional.empty();
    }
}