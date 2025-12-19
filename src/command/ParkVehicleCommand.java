package command;

import model.ParkingLot;
import model.Ticket;
import model.Vehicle;
import model.VehicleType;
import constants.ParkingConstants;
import exception.ParkingException;

/**
 * Command to park a vehicle
 * Follows Command Pattern and Single Responsibility Principle
 */
public class ParkVehicleCommand implements ICommand {
    private final ParkingLot parkingLot;
    private final VehicleType vehicleType;
    private final String regNo;
    private final String color;

    public ParkVehicleCommand(ParkingLot parkingLot, VehicleType vehicleType, String regNo, String color) {
        this.parkingLot = parkingLot;
        this.vehicleType = vehicleType;
        this.regNo = regNo;
        this.color = color;
    }

    @Override
    public void execute() {
        if (parkingLot == null) {
            System.out.println(ParkingConstants.PARKING_LOT_NOT_CREATED);
            return;
        }

        try {
            Vehicle vehicle = new Vehicle(vehicleType, regNo, color);
            Ticket ticket = parkingLot.parkVehicle(vehicle);
            System.out.println("Parked vehicle. Ticket ID: " + ticket.getTicketId());
        } catch (ParkingException e) {
            if (e.getMessage().equals(ParkingConstants.PARKING_LOT_FULL)) {
                System.out.println(ParkingConstants.PARKING_LOT_FULL);
            } else {
                System.out.println("Error parking vehicle: " + e.getMessage());
            }
        } catch (Exception e) {
            System.out.println("Error parking vehicle: " + e.getMessage());
        }
    }
}

