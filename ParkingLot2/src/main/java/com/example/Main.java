package com.example;

import java.util.*;
import java.time.*; // ✅ Import for LocalDateTime

public class Main {
    public static void main(String[] args) {

        // 1️⃣ Create parking spots
        List<ParkingSpot> spotsLevel1 = new ArrayList<>();
        spotsLevel1.add(new ParkingSpot("S1", ParkingSpotType.CAR_PARKING_SPOT, ParkingStatus.AVAILABLE));
        spotsLevel1.add(new ParkingSpot("S2", ParkingSpotType.BIKE_PARKING_SPOT, ParkingStatus.AVAILABLE));
        spotsLevel1.add(new ParkingSpot("S3", ParkingSpotType.TRUCK_PARKING_SPOT, ParkingStatus.AVAILABLE));

        // 2️⃣ Create level and add to parking lot
        Level level1 = new Level("L1", spotsLevel1);
        List<Level> levels = Arrays.asList(level1);

        // 3️⃣ Create entries and exits
        Entry entry1 = new Entry("E1");
        entry1.setParkingStrategy(new RandomParkingStrategy());
        List<Entry> entries = Arrays.asList(entry1);

        Exit exit1 = new Exit("X1");
        List<Exit> exits = Arrays.asList(exit1);

        // 4️⃣ Create parking lot
        ParkingLot parkingLot = new ParkingLot("PL1", levels, entries, exits);

        // 5️⃣ Create vehicles
        Vehicle car = new Vehicle("V1", VehicleType.CAR);
        Vehicle bike = new Vehicle("V2", VehicleType.BIKE);
        Vehicle truck = new Vehicle("V3", VehicleType.TRUCK);

        // 6️⃣ Simulate CAR entering
        System.out.println("\n🚗 Car entering...");
        ParkingSpot carSpot = entry1.findParkingSpot(car, parkingLot);
        Ticket carTicket = entry1.reserveParkingSpot(car, carSpot);
        System.out.println("Car parked at spot: " + carSpot.getSpotId() + ", Ticket ID: " + carTicket.getTicketId() + " parking spot: " + carSpot.getSpotId());

        // 7️⃣ Simulate BIKE entering
        System.out.println("\n🏍️ Bike entering...");
        ParkingSpot bikeSpot = entry1.findParkingSpot(bike, parkingLot);
        Ticket bikeTicket = entry1.reserveParkingSpot(bike, bikeSpot);
        System.out.println("Bike parked at spot: " + bikeSpot.getSpotId() + ", Ticket ID: " + bikeTicket.getTicketId() + " parking spot: " + bikeSpot.getSpotId());

        // 8️⃣ Simulate TRUCK entering
        System.out.println("\n🚚 Truck entering...");
        ParkingSpot truckSpot = entry1.findParkingSpot(truck, parkingLot);
        Ticket truckTicket = entry1.reserveParkingSpot(truck, truckSpot);
        System.out.println("Truck parked at spot: " + truckSpot.getSpotId() + ", Ticket ID: " + truckTicket.getTicketId() + " parking spot: " + truckSpot.getSpotId());

        // Simulate some time passing (mock)
        try {
            Thread.sleep(2000); // wait 2 seconds
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        // 9️⃣ Vehicle exits
        System.out.println("\n🚗 Car exiting...");

        System.out.println(carTicket.getParkingSpot().getSpotId());
        int carFare = exit1.calculateFare(carTicket);
        System.out.println("Fare for car: " + carFare);
        exit1.makePayment(carFare);

        System.out.println("\n🏍️ Bike exiting...");
        int bikeFare = exit1.calculateFare(bikeTicket);
        System.out.println("Fare for bike: " + bikeFare);
        exit1.makePayment(bikeFare);

        System.out.println("\n🚚 Truck exiting...");
        int truckFare = exit1.calculateFare(truckTicket);
        System.out.println("Fare for truck: " + truckFare);
        exit1.makePayment(truckFare);

        // 10️⃣ Display final spot statuses
        System.out.println("\nFinal Parking Spot Statuses:");
        for (ParkingSpot spot : spotsLevel1) {
            System.out.println(spot.getSpotId() + " -> " + spot.getParkingStatus());
        }
    }
}




// ===================== ENUMS =====================

enum VehicleType {
    CAR,
    BIKE,
    TRUCK
}

enum ParkingSpotType {
    CAR_PARKING_SPOT,
    BIKE_PARKING_SPOT,
    TRUCK_PARKING_SPOT
}

enum ParkingStatus {
    AVAILABLE,
    OCCUPIED
}

// ===================== DIRECT CLASSES =====================

class ParkingLot {
    private String parkingLotId;
    private List<Level> levels;
    private List<Entry> entries;
    private List<Exit> exits;

    public ParkingLot(String parkingLotId, List<Level> levels, List<Entry> entries, List<Exit> exits) {
        this.parkingLotId = parkingLotId;
        this.levels = levels;
        this.entries = entries;
        this.exits = exits;
    }

    public String getParkingLotId() {
        return parkingLotId;
    }

    public void setParkingLotId(String parkingLotId) {
        this.parkingLotId = parkingLotId;
    }

    public List<Level> getLevels() {
        return levels;
    }

    public void setLevels(List<Level> levels) {
        this.levels = levels;
    }

    public List<Entry> getEntries() {
        return entries;
    }

    public void setEntries(List<Entry> entries) {
        this.entries = entries;
    }

    public List<Exit> getExits() {
        return exits;
    }

    public void setExits(List<Exit> exits) {
        this.exits = exits;
    }
}

class Level {
    private String levelId;
    private List<ParkingSpot> parkingSpots;

    public Level(String levelId, List<ParkingSpot> parkingSpots) {
        this.levelId = levelId;
        this.parkingSpots = parkingSpots;
    }

    public String getLevelId() {
        return levelId;
    }

    public void setLevelId(String levelId) {
        this.levelId = levelId;
    }

    public List<ParkingSpot> getParkingSpots() {
        return parkingSpots;
    }

    public void setParkingSpots(List<ParkingSpot> parkingSpots) {
        this.parkingSpots = parkingSpots;
    }
}

class ParkingSpot {
    private String spotId;
    private ParkingSpotType parkingSpotType;
    private ParkingStatus parkingStatus;

    public ParkingSpot(String spotId, ParkingSpotType parkingSpotType, ParkingStatus parkingStatus) {
        this.spotId = spotId;
        this.parkingSpotType = parkingSpotType;
        this.parkingStatus = parkingStatus;
    }

    public String getSpotId() {
        return spotId;
    }

    public void setSpotId(String spotId) {
        this.spotId = spotId;
    }

    public ParkingSpotType getParkingSpotType() {
        return parkingSpotType;
    }

    public void setParkingSpotType(ParkingSpotType parkingSpotType) {
        this.parkingSpotType = parkingSpotType;
    }

    public ParkingStatus getParkingStatus() {
        return parkingStatus;
    }

    public void setParkingStatus(ParkingStatus parkingStatus) {
        this.parkingStatus = parkingStatus;
    }
}

class Vehicle {
    private String vehicleId;
    private VehicleType vehicleType;

    public Vehicle(String vehicleId, VehicleType vehicleType) {
        this.vehicleId = vehicleId;
        this.vehicleType = vehicleType;
    }

    public String getVehicleId() {
        return vehicleId;
    }

    public void setVehicleId(String vehicleId) {
        this.vehicleId = vehicleId;
    }

    public VehicleType getVehicleType() {
        return vehicleType;
    }

    public void setVehicleType(VehicleType vehicleType) {
        this.vehicleType = vehicleType;
    }
}

interface ParkingStrategy{
    ParkingSpot getParkingSpot(Vehicle vehicle , ParkingLot parkingLot);
}

class ParkingSpotFactory{

    static ParkingSpotType getParkingSpotType(Vehicle vehicle) {
        if(vehicle.getVehicleType().equals( VehicleType.CAR)) {
            return ParkingSpotType.CAR_PARKING_SPOT;
        }
        else if(vehicle.getVehicleType().equals( VehicleType.BIKE)) {
            return ParkingSpotType.BIKE_PARKING_SPOT;
        }
        else if(vehicle.getVehicleType().equals( VehicleType.TRUCK)) {
            return ParkingSpotType.TRUCK_PARKING_SPOT;
        }
        return null;
    }

}

class RandomParkingStrategy implements ParkingStrategy{
    public ParkingSpot getParkingSpot(Vehicle vehicle , ParkingLot parkingLot){

        ParkingSpotType parkingSpotType = ParkingSpotFactory.getParkingSpotType(vehicle);
        for(Level level : parkingLot.getLevels()){
            for(ParkingSpot parkingSpot : level.getParkingSpots()){
                if(parkingSpot.getParkingSpotType().equals(parkingSpotType)){
                    return parkingSpot;
                }
            }
        }
        return null;
    }
}

class Entry {
    private String entryId;
    private ParkingStrategy parkingStrategy;

    public Entry(String entryId) {
        this.entryId = entryId;
    }

    public ParkingStrategy getParkingStrategy() {
        return parkingStrategy;
    }

    public void setParkingStrategy(ParkingStrategy parkingStrategy) {
        this.parkingStrategy = parkingStrategy;
    }

    public String getEntryId() {
        return entryId;
    }

    public void setEntryId(String entryId) {
        this.entryId = entryId;
    }

    public ParkingSpot findParkingSpot(Vehicle vehicle , ParkingLot parkingLot) {
        // TODO: Implement logic to find appropriate parking spot based on vehicle type
        ParkingSpot parkingSpot = parkingStrategy.getParkingSpot(vehicle , parkingLot);
        if(parkingSpot == null){
            System.out.println("ParkingSpot not found");
            return null;
        }


        return parkingSpot;
    }

    public synchronized Ticket reserveParkingSpot(Vehicle vehicle , ParkingSpot parkingSpot) {

        if (parkingSpot.getParkingStatus() == ParkingStatus.OCCUPIED) {
            throw new RuntimeException("Spot already occupied!");
        }
        parkingSpot.setParkingStatus(ParkingStatus.OCCUPIED);

        Ticket ticket = new Ticket(vehicle , parkingSpot);

        System.out.println("ticketId = " + ticket.getTicketId());
        System.out.println("parkingSpot = " + ticket.getParkingSpot().getSpotId());
        System.out.println("Vehicle = " + vehicle.getVehicleId());
        return ticket;
    }
}

class Exit {
    private String exitId;

    public Exit(String exitId) {
        this.exitId = exitId;
    }

    public String getExitId() {
        return exitId;
    }

    public void setExitId(String exitId) {
        this.exitId = exitId;
    }

    public int calculateFare(Ticket ticket) {
        // TODO: Implement logic to calculate fare based on parking duration

        long duration = Duration.between(ticket.getEntryTime(), LocalDateTime.now()).getSeconds();
        System.out.println("----" + ticket.getParkingSpot().getSpotId() + "----");
        unreserveParkingSpot(ticket.getParkingSpot());

        System.out.println("duration = " + duration);

        return (int)duration * 10;
    }

    public void makePayment(int amount) {
        // TODO: Implement logic to process payment

        if(Math.random() < 0.5) {
            System.out.println("Payment failed");
            return;
        }
        System.out.println("Payment of amount " + amount + " successfull");

    }

    public void unreserveParkingSpot(ParkingSpot parkingSpot) {
        // TODO: Implement logic to mark parking spot as available again

        parkingSpot.setParkingStatus(ParkingStatus.AVAILABLE);
    }
}

// ===================== JOIN CLASS =====================

class Ticket {
    private String ticketId;
    private Vehicle vehicle;
    private ParkingSpot parkingSpot;
    private LocalDateTime entryTime;

    public Ticket(Vehicle vehicle, ParkingSpot parkingSpot) {
        this.ticketId = UUID.randomUUID().toString();
        this.vehicle = vehicle;
        this.parkingSpot = parkingSpot;
        this.entryTime = LocalDateTime.now();
    }

    public LocalDateTime getEntryTime() {
        return entryTime;
    }

    public void setEntryTime(LocalDateTime entryTime) {
        this.entryTime = entryTime;
    }

    public String getTicketId() {
        return ticketId;
    }

    public void setTicketId(String ticketId) {
        this.ticketId = ticketId;
    }

    public Vehicle getVehicle() {
        return vehicle;
    }

    public void setVehicle(Vehicle vehicle) {
        this.vehicle = vehicle;
    }

    public ParkingSpot getParkingSpot() {
        return parkingSpot;
    }

    public void setParkingSpot(ParkingSpot parkingSpot) {
        this.parkingSpot = parkingSpot;
    }
}



