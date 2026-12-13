package com.hashish.parkinglot.pricing;

import com.hashish.parkinglot.model.Ticket;
import com.hashish.parkinglot.model.VehicleType;
import java.time.Duration;
import java.time.Instant;
import java.util.Map;

public class HourlyPricing implements PricingStrategy {
    private static final Map<VehicleType, Integer> RATE_PER_HOUR = Map.of(
            VehicleType.MOTORCYCLE, 1,
            VehicleType.CAR, 2,
            VehicleType.TRUCK, 4);

    @Override
    public double fee(Ticket ticket, Instant exitTime) {
        long seconds = Duration.between(ticket.getEntryTime(), exitTime).getSeconds();
        long hours = Math.max(1, (seconds + 3599) / 3600); // round up, minimum 1 hour
        return hours * RATE_PER_HOUR.get(ticket.getVehicle().type());
    }
}