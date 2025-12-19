package strategy;

import model.ParkingFloor;
import model.VehicleType;
import java.util.List;

/**
 * Strategy to display free slot numbers
 * Follows Single Responsibility Principle
 */
public class FreeSlotsDisplayStrategy implements IDisplayStrategy {
    
    @Override
    public void display(List<ParkingFloor> floors, VehicleType vehicleType) {
        for (ParkingFloor floor : floors) {
            List<Integer> freeSlots = floor.getFreeSlots(vehicleType);
            System.out.print("Free slots for " + vehicleType + 
                           " on Floor " + floor.getFloorNumber() + ": ");
            
            if (freeSlots.isEmpty()) {
                System.out.println();
            } else {
                printSlotNumbers(freeSlots);
            }
        }
    }
    
    private void printSlotNumbers(List<Integer> slots) {
        for (int i = 0; i < slots.size(); i++) {
            System.out.print(slots.get(i));
            if (i < slots.size() - 1) {
                System.out.print(",");
            }
        }
        System.out.println();
    }
}

