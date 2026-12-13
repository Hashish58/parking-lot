package com.hashish.parkinglot.model;
import java.util.List;

public enum VehicleType {
    MOTORCYCLE(List.of(SpotType.COMPACT, SpotType.REGULAR,SpotType.LARGE)),
    CAR(List.of(SpotType.REGULAR, SpotType.LARGE)),
    TRUCK(List.of(SpotType.LARGE));

    private final List<SpotType> compatibleSpots;

    VehicleType(List<SpotType> compatibleSpots) {
          this.compatibleSpots = compatibleSpots;
    }

     public List<SpotType> compatibleSpots() {
        return compatibleSpots;
    }
}