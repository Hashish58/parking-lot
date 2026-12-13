classDiagram
    class ParkingLot {
        -List~ParkingFloor~ floors
        -Map~String,Ticket~ active
        -PricingStrategy pricing
        +getInstance() ParkingLot
        +park(Vehicle) Ticket
        +unpark(String) double
        +setPricing(PricingStrategy)
    }
    class ParkingFloor {
        -int id
        -List~ParkingSpot~ spots
        +findSpot(Vehicle) Optional~ParkingSpot~
    }
    class ParkingSpot {
        -int id
        -SpotType type
        -Vehicle vehicle
        +isFree() boolean
        +park(Vehicle)
        +leave()
    }
    class Vehicle {
        -String plate
        -VehicleType type
    }
    class Ticket {
        -String id
        -Instant entry
    }
    class PricingStrategy {
        <<interface>>
        +fee(Ticket, Instant) double
    }
    class HourlyPricing
    class VehicleType {
        <<enumeration>>
        MOTORCYCLE
        CAR
        TRUCK
    }
    class SpotType {
        <<enumeration>>
        COMPACT
        REGULAR
        LARGE
    }

    ParkingLot "1" *-- "1..*" ParkingFloor
    ParkingFloor "1" *-- "1..*" ParkingSpot
    ParkingSpot "1" --> "0..1" Vehicle : holds
    Ticket --> Vehicle
    Ticket --> ParkingSpot
    ParkingLot "1" o-- "*" Ticket : active
    ParkingLot --> PricingStrategy
    HourlyPricing ..|> PricingStrategy
    HourlyPricing ..> Ticket
    Vehicle --> VehicleType
    ParkingSpot --> SpotType