package com.hashish.parkinglot.model;

import java.util.Objects;

public final class Vehicle {
    private final String plate;
    private final VehicleType type;

    public Vehicle(String plate, VehicleType type) {
        this.plate = Objects.requireNonNull(plate, "plate");
        this.type = Objects.requireNonNull(type, "type");
    }

    public String plate() { return plate; }
    public VehicleType type() { return type; }
}