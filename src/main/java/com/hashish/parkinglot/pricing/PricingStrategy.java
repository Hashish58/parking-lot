package com.hashish.parkinglot.pricing;

import com.hashish.parkinglot.model.Ticket;
import java.time.Instant;

public interface PricingStrategy {
    double fee(Ticket ticket, Instant exitTime);
}