package com.hashish.parkinglot;

import com.hashish.parkinglot.model.ParkingSpot;
import com.hashish.parkinglot.model.SpotType;
import com.hashish.parkinglot.model.Ticket;
import com.hashish.parkinglot.model.Vehicle;
import com.hashish.parkinglot.model.VehicleType;
import com.hashish.parkinglot.service.ParkingFloor;
import com.hashish.parkinglot.service.ParkingLot;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        ParkingLot lot = new ParkingLot();
        lot.addFloor(new ParkingFloor(1, List.of(
                new ParkingSpot(1, SpotType.COMPACT),
                new ParkingSpot(2, SpotType.REGULAR),
                new ParkingSpot(3, SpotType.LARGE))));

        Ticket t = lot.park(new Vehicle("KA01AB1234", VehicleType.CAR));
        System.out.println("Parked on floor " + t.getFloorId()
                + ", spot " + t.getSpot().getId() + ", ticket " + t.getId());

        double fee = lot.unpark(t.getId());
        System.out.println("Fee: " + fee);
    }
}