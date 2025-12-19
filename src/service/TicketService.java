package service;

import model.Ticket;
import model.Vehicle;
import constants.ParkingConstants;
import exception.ParkingException;

/**
 * Implementation of ticket service
 * Follows Single Responsibility Principle - handles only ticket operations
 */
public class TicketService implements ITicketService {
    
    @Override
    public Ticket generateTicket(String parkingLotId, int floorNumber, int slotNumber, Vehicle vehicle) {
        String ticketId = buildTicketId(parkingLotId, floorNumber, slotNumber);
        return new Ticket(ticketId, vehicle);
    }
    
    @Override
    public boolean isValidTicket(String ticketId) {
        if (ticketId == null || ticketId.trim().isEmpty()) {
            return false;
        }
        
        String[] parts = ticketId.split(ParkingConstants.TICKET_ID_SEPARATOR);
        return parts.length == 3;
    }
    
    @Override
    public TicketLocation parseTicketLocation(String ticketId) throws ParkingException {
        if (!isValidTicket(ticketId)) {
            throw new ParkingException("Invalid ticket format: " + ticketId);
        }
        
        String[] parts = ticketId.split(ParkingConstants.TICKET_ID_SEPARATOR);
        
        try {
            int floorNumber = Integer.parseInt(parts[1]);
            int slotNumber = Integer.parseInt(parts[2]);
            return new TicketLocation(floorNumber, slotNumber);
        } catch (NumberFormatException e) {
            throw new ParkingException("Invalid ticket ID numbers: " + ticketId, e);
        }
    }
    
    private String buildTicketId(String parkingLotId, int floorNumber, int slotNumber) {
        return parkingLotId + ParkingConstants.TICKET_ID_SEPARATOR + 
               floorNumber + ParkingConstants.TICKET_ID_SEPARATOR + 
               slotNumber;
    }
}

