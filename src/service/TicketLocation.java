package service;

/**
 * Value object representing parsed ticket location
 * Follows clean code principle of explicit types
 */
public class TicketLocation {
    private final int floorNumber;
    private final int slotNumber;

    public TicketLocation(int floorNumber, int slotNumber) {
        this.floorNumber = floorNumber;
        this.slotNumber = slotNumber;
    }

    public int getFloorNumber() {
        return floorNumber;
    }

    public int getSlotNumber() {
        return slotNumber;
    }
}

