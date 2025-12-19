package constants;

/**
 * Constants for parking lot configuration
 * Eliminates magic numbers and centralizes configuration
 */
public class ParkingConstants {
    // Slot allocation per floor
    public static final int TRUCK_SLOTS_START = 1;
    public static final int TRUCK_SLOTS_COUNT = 1;
    
    public static final int BIKE_SLOTS_START = 2;
    public static final int BIKE_SLOTS_COUNT = 2;
    
    public static final int CAR_SLOTS_START = 4;
    
    // Ticket ID format
    public static final String TICKET_ID_SEPARATOR = "_";
    
    // Messages
    public static final String PARKING_LOT_FULL = "Parking Lot Full";
    public static final String INVALID_TICKET = "Invalid Ticket";
    public static final String PARKING_LOT_NOT_CREATED = "Parking lot not created";
    public static final String INVALID_COMMAND = "Invalid command";
    
    private ParkingConstants() {
        // Prevent instantiation
    }
}

