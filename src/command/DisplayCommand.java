package command;

import model.ParkingLot;
import model.VehicleType;
import constants.ParkingConstants;
import factory.DisplayStrategyFactory;
import strategy.IDisplayStrategy;

/**
 * Command to display parking information
 * Follows Command Pattern and Single Responsibility Principle
 */
public class DisplayCommand implements ICommand {
    private final ParkingLot parkingLot;
    private final VehicleType vehicleType;
    private final String displayType;

    public DisplayCommand(ParkingLot parkingLot, String displayType, VehicleType vehicleType) {
        this.parkingLot = parkingLot;
        this.displayType = displayType;
        this.vehicleType = vehicleType;
    }

    @Override
    public void execute() {
        if (parkingLot == null) {
            System.out.println(ParkingConstants.PARKING_LOT_NOT_CREATED);
            return;
        }

        try {
            IDisplayStrategy strategy = DisplayStrategyFactory.createStrategyFromString(displayType);
            parkingLot.displayInformation(vehicleType, strategy);
        } catch (IllegalArgumentException e) {
            System.out.println("Invalid display type: " + displayType);
        } catch (Exception e) {
            System.out.println("Error displaying information: " + e.getMessage());
        }
    }
}

