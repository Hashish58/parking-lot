package com.hashish.parkinglot.model;

public class ParkingSpot {
    private final int id;
    private final SpotType mSpotType;
    private  Vehicle mVehichle = null;

    public ParkingSpot(int id, SpotType spotType) {
        this.id = id;
        mSpotType=spotType;
    }

    public int getId() { return id; }
    public SpotType getType() { return mSpotType; }
    public boolean isFree() {
        return mVehichle == null;
    }

    public void park(Vehicle vehicle) {
        if(!isFree()) {
            throw new IllegalStateException("Spot" + id + " is already occupied");
        }
        mVehichle = vehicle;
    }

    public void leave() {
        mVehichle = null;
    }
}