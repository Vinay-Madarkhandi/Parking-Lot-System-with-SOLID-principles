package command;

import model.ParkingLot;
import service.ITicketService;
import service.TicketService;

/**
 * Command to create a parking lot
 * Follows Command Pattern and Single Responsibility Principle
 */
public class CreateParkingLotCommand implements ICommand {
    private final String parkingLotId;
    private final int numberOfFloors;
    private final int slotsPerFloor;
    private ParkingLot parkingLot;

    public CreateParkingLotCommand(String parkingLotId, int numberOfFloors, int slotsPerFloor) {
        this.parkingLotId = parkingLotId;
        this.numberOfFloors = numberOfFloors;
        this.slotsPerFloor = slotsPerFloor;
    }

    @Override
    public void execute() {
        try {
            ITicketService ticketService = new TicketService();
            parkingLot = new ParkingLot(parkingLotId, numberOfFloors, slotsPerFloor, ticketService);
            System.out.println("Created parking lot with " + numberOfFloors + 
                             " floors and " + slotsPerFloor + " slots per floor");
        } catch (Exception e) {
            System.out.println("Error creating parking lot: " + e.getMessage());
        }
    }

    public ParkingLot getParkingLot() {
        return parkingLot;
    }
}

