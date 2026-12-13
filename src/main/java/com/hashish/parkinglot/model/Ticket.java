package com.hashish.parkinglot.model;

import java.time.Instant;
import java.util.UUID;

public final class Ticket {
    private final String id = UUID.randomUUID().toString();
    private final Vehicle mVehicle;
    private final ParkingSpot mSpot;
    private final int mFloorId;
    private final Instant mEntryTime;
    
     public Ticket(Vehicle vehicle, ParkingSpot spot, int floorId, Instant entryTime) {
        mVehicle = vehicle;
        mSpot = spot;
        mFloorId = floorId;
        mEntryTime = entryTime;
    }

    public String getId() { return id; }
    public Vehicle getVehicle() { return mVehicle; }
    public ParkingSpot getSpot() { return mSpot; }
    public int getFloorId() { return mFloorId; }
    public Instant getEntryTime() { return mEntryTime; }

}
