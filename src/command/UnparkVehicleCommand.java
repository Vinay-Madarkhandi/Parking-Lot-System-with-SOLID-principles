package command;

import model.ParkingLot;
import model.Vehicle;
import constants.ParkingConstants;
import exception.ParkingException;

/**
 * Command to unpark a vehicle
 * Follows Command Pattern and Single Responsibility Principle
 */
public class UnparkVehicleCommand implements ICommand {
    private final ParkingLot parkingLot;
    private final String ticketId;

    public UnparkVehicleCommand(ParkingLot parkingLot, String ticketId) {
        this.parkingLot = parkingLot;
        this.ticketId = ticketId;
    }

    @Override
    public void execute() {
        if (parkingLot == null) {
            System.out.println(ParkingConstants.PARKING_LOT_NOT_CREATED);
            return;
        }

        try {
            Vehicle vehicle = parkingLot.unparkVehicle(ticketId);
            System.out.println("Unparked vehicle with Registration Number: " + 
                             vehicle.getVehicleNumber() + " and Color: " + vehicle.getVehicleColor());
        } catch (ParkingException e) {
            if (e.getMessage().equals(ParkingConstants.INVALID_TICKET) || 
                e.getMessage().contains("Invalid")) {
                System.out.println(ParkingConstants.INVALID_TICKET);
            } else {
                System.out.println("Error unparking vehicle: " + e.getMessage());
            }
        } catch (Exception e) {
            System.out.println("Error unparking vehicle: " + e.getMessage());
        }
    }
}

