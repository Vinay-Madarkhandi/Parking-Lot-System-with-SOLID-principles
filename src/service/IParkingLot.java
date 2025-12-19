package service;

import model.Ticket;
import model.Vehicle;
import model.VehicleType;
import exception.ParkingException;

/**
 * Interface for parking lot operations
 * Follows Dependency Inversion Principle - depend on abstractions
 */
public interface IParkingLot {
    /**
     * Parks a vehicle and returns a ticket
     */
    Ticket parkVehicle(Vehicle vehicle) throws ParkingException;
    
    /**
     * Unparks a vehicle given a ticket ID
     */
    Vehicle unparkVehicle(String ticketId) throws ParkingException;
    
    /**
     * Display information based on strategy
     */
    void displayInformation(VehicleType vehicleType, strategy.IDisplayStrategy displayStrategy);
    
    /**
     * Get parking lot ID
     */
    String getParkingLotId();
    
    /**
     * Get number of floors
     */
    int getNumberOfFloors();
}

