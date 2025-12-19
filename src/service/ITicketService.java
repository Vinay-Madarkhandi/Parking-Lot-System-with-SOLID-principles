package service;

import model.Ticket;
import model.Vehicle;
import exception.ParkingException;

/**
 * Interface for ticket service operations
 * Follows Interface Segregation Principle
 */
public interface ITicketService {
    /**
     * Generates a ticket for a parked vehicle
     */
    Ticket generateTicket(String parkingLotId, int floorNumber, int slotNumber, Vehicle vehicle);
    
    /**
     * Validates a ticket
     */
    boolean isValidTicket(String ticketId);
    
    /**
     * Parses location from ticket ID
     */
    TicketLocation parseTicketLocation(String ticketId) throws ParkingException;
}

