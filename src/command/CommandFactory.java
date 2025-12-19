package command;

import model.ParkingLot;
import model.VehicleType;

/**
 * Factory for creating command objects
 * Follows Factory Pattern and reduces complexity in main class
 */
public class CommandFactory {
    
    /**
     * Creates a command from parsed input
     */
    public static ICommand createCommand(String[] parts, ParkingLot currentParkingLot) {
        if (parts == null || parts.length == 0) {
            throw new IllegalArgumentException("Command parts cannot be null or empty");
        }
        
        String commandType = parts[0].toLowerCase();
        
        switch (commandType) {
            case "create_parking_lot":
                return createParkingLotCommand(parts);
            case "park_vehicle":
                return createParkVehicleCommand(parts, currentParkingLot);
            case "unpark_vehicle":
                return createUnparkVehicleCommand(parts, currentParkingLot);
            case "display":
                return createDisplayCommand(parts, currentParkingLot);
            default:
                throw new IllegalArgumentException("Unknown command: " + commandType);
        }
    }
    
    private static CreateParkingLotCommand createParkingLotCommand(String[] parts) {
        if (parts.length != 4) {
            throw new IllegalArgumentException("Invalid command format for create_parking_lot");
        }
        
        String parkingLotId = parts[1];
        int numberOfFloors = Integer.parseInt(parts[2]);
        int slotsPerFloor = Integer.parseInt(parts[3]);
        
        return new CreateParkingLotCommand(parkingLotId, numberOfFloors, slotsPerFloor);
    }
    
    private static ParkVehicleCommand createParkVehicleCommand(String[] parts, ParkingLot parkingLot) {
        if (parts.length != 4) {
            throw new IllegalArgumentException("Invalid command format for park_vehicle");
        }
        
        VehicleType vehicleType = VehicleType.valueOf(parts[1].toUpperCase());
        String regNo = parts[2];
        String color = parts[3];
        
        return new ParkVehicleCommand(parkingLot, vehicleType, regNo, color);
    }
    
    private static UnparkVehicleCommand createUnparkVehicleCommand(String[] parts, ParkingLot parkingLot) {
        if (parts.length != 2) {
            throw new IllegalArgumentException("Invalid command format for unpark_vehicle");
        }
        
        String ticketId = parts[1];
        return new UnparkVehicleCommand(parkingLot, ticketId);
    }
    
    private static DisplayCommand createDisplayCommand(String[] parts, ParkingLot parkingLot) {
        if (parts.length != 3) {
            throw new IllegalArgumentException("Invalid command format for display");
        }
        
        String displayType = parts[1];
        VehicleType vehicleType = VehicleType.valueOf(parts[2].toUpperCase());
        
        return new DisplayCommand(parkingLot, displayType, vehicleType);
    }
}

