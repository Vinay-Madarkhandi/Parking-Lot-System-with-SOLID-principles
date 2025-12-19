package model;

import constants.ParkingConstants;
import java.util.ArrayList;
import java.util.List;

/**
 * Represents a parking floor
 * Follows Single Responsibility Principle - manages single floor operations
 */
public class ParkingFloor {
    private final int floorNumber;
    private final List<ParkingSlot> slots;

    public ParkingFloor(int floorNumber, int numberOfSlots) {
        validateInputs(floorNumber, numberOfSlots);
        this.floorNumber = floorNumber;
        this.slots = new ArrayList<>();
        initializeSlots(numberOfSlots);
    }
    
    private void validateInputs(int floorNumber, int numberOfSlots) {
        if (floorNumber <= 0) {
            throw new IllegalArgumentException("Floor number must be positive");
        }
        if (numberOfSlots <= 0) {
            throw new IllegalArgumentException("Number of slots must be positive");
        }
    }

    private void initializeSlots(int numberOfSlots) {
        // First slot for TRUCK (using constants instead of magic numbers)
        if (numberOfSlots >= ParkingConstants.TRUCK_SLOTS_START) {
            for (int i = 0; i < ParkingConstants.TRUCK_SLOTS_COUNT && i < numberOfSlots; i++) {
                slots.add(new ParkingSlot(ParkingConstants.TRUCK_SLOTS_START + i, VehicleType.TRUCK));
            }
        }
        
        // Next 2 slots for BIKE
        int bikeSlotEnd = ParkingConstants.BIKE_SLOTS_START + ParkingConstants.BIKE_SLOTS_COUNT - 1;
        for (int i = ParkingConstants.BIKE_SLOTS_START; i <= bikeSlotEnd && i <= numberOfSlots; i++) {
            slots.add(new ParkingSlot(i, VehicleType.BIKE));
        }
        
        // Remaining slots for CAR
        for (int i = ParkingConstants.CAR_SLOTS_START; i <= numberOfSlots; i++) {
            slots.add(new ParkingSlot(i, VehicleType.CAR));
        }
    }

    public int getFloorNumber() {
        return floorNumber;
    }

    public ParkingSlot findAvailableSlot(VehicleType vehicleType) {
        for (ParkingSlot slot : slots) {
            if (slot.canPark(vehicleType)) {
                return slot;
            }
        }
        return null;
    }

    public ParkingSlot getSlot(int slotNumber) {
        if (slotNumber < 1 || slotNumber > slots.size()) {
            return null;
        }
        return slots.get(slotNumber - 1);
    }

    public int getFreeCount(VehicleType vehicleType) {
        int count = 0;
        for (ParkingSlot slot : slots) {
            if (slot.getAllowedVehicleType() == vehicleType && !slot.isOccupied()) {
                count++;
            }
        }
        return count;
    }

    public List<Integer> getFreeSlots(VehicleType vehicleType) {
        List<Integer> freeSlots = new ArrayList<>();
        for (ParkingSlot slot : slots) {
            if (slot.getAllowedVehicleType() == vehicleType && !slot.isOccupied()) {
                freeSlots.add(slot.getSlotNumber());
            }
        }
        return freeSlots;
    }

    public List<Integer> getOccupiedSlots(VehicleType vehicleType) {
        List<Integer> occupiedSlots = new ArrayList<>();
        for (ParkingSlot slot : slots) {
            if (slot.getAllowedVehicleType() == vehicleType && slot.isOccupied()) {
                occupiedSlots.add(slot.getSlotNumber());
            }
        }
        return occupiedSlots;
    }
}

