package model;

/**
 * Immutable Ticket entity
 * Follows clean code principles with proper validation
 */
public class Ticket {
    private final String ticketId;
    private final Vehicle vehicle;

    public Ticket(String ticketId, Vehicle vehicle) {
        validateInputs(ticketId, vehicle);
        this.ticketId = ticketId;
        this.vehicle = vehicle;
    }
    
    private void validateInputs(String ticketId, Vehicle vehicle) {
        if (ticketId == null || ticketId.trim().isEmpty()) {
            throw new IllegalArgumentException("Ticket ID cannot be null or empty");
        }
        if (vehicle == null) {
            throw new IllegalArgumentException("Vehicle cannot be null");
        }
    }

    public String getTicketId() {
        return ticketId;
    }

    public Vehicle getVehicle() {
        return vehicle;
    }
}

