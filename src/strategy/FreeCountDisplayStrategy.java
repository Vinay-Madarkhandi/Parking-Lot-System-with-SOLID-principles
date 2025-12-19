package strategy;

import model.ParkingFloor;
import model.VehicleType;
import java.util.List;

/**
 * Strategy to display free slot count
 * Follows Single Responsibility Principle
 */
public class FreeCountDisplayStrategy implements IDisplayStrategy {
    
    @Override
    public void display(List<ParkingFloor> floors, VehicleType vehicleType) {
        for (ParkingFloor floor : floors) {
            int freeCount = floor.getFreeCount(vehicleType);
            System.out.println("No. of free slots for " + vehicleType + 
                             " on Floor " + floor.getFloorNumber() + ": " + freeCount);
        }
    }
}

