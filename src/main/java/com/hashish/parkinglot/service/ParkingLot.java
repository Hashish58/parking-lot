package com.hashish.parkinglot.service;

import com.hashish.parkinglot.exception.InvalidTicketException;
import com.hashish.parkinglot.exception.ParkingLotFullException;
import com.hashish.parkinglot.model.ParkingSpot;
import com.hashish.parkinglot.model.Ticket;
import com.hashish.parkinglot.model.Vehicle;
import com.hashish.parkinglot.pricing.HourlyPricing;
import com.hashish.parkinglot.pricing.PricingStrategy;
import java.time.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

public class ParkingLot {
    private final List<ParkingFloor> floors = new ArrayList<>();
    private final Map<String, Ticket> activeTickets = new HashMap<>();
    private final Clock mClock;
    private PricingStrategy mPricing;

    public ParkingLot() {
        this(new HourlyPricing(), Clock.systemUTC());
    }

    public ParkingLot(PricingStrategy pricing, Clock clock) {
        mPricing = pricing;
        mClock = clock;
    }

    public synchronized void addFloor(ParkingFloor floor) {
        floors.add(floor);
    }

    public synchronized void setPricing(PricingStrategy pricing) {
        mPricing = pricing;
    }

    public synchronized Ticket park(Vehicle vehicle) {
        for (ParkingFloor floor : floors) {
            Optional<ParkingSpot> spot = floor.findSpot(vehicle);
            if (spot.isPresent()) {
                spot.get().park(vehicle);
                Ticket ticket = new Ticket(vehicle, spot.get(), floor.getId(), mClock.instant());
                activeTickets.put(ticket.getId(), ticket);
                return ticket;
            }
        }
        throw new ParkingLotFullException("No spot available for " + vehicle.type());
    }

    public synchronized double unpark(String ticketId) {
        Ticket ticket = activeTickets.remove(ticketId);
        if (ticket == null) {
            throw new InvalidTicketException("Invalid or already used ticket: " + ticketId);
        }
        ticket.getSpot().leave();
        return mPricing.fee(ticket, mClock.instant());
    }
}