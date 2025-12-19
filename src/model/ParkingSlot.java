package model;

/**
 * Represents a parking slot
 * Follows Single Responsibility Principle - manages single slot state
 */
public class ParkingSlot {
    private final int slotNumber;
    private final VehicleType allowedVehicleType;
    private boolean isOccupied;
    private Vehicle parkedVehicle;

    public ParkingSlot(int slotNumber, VehicleType allowedVehicleType) {
        validateInputs(slotNumber, allowedVehicleType);
        this.slotNumber = slotNumber;
        this.allowedVehicleType = allowedVehicleType;
        this.isOccupied = false;
        this.parkedVehicle = null;
    }
    
    private void validateInputs(int slotNumber, VehicleType allowedVehicleType) {
        if (slotNumber <= 0) {
            throw new IllegalArgumentException("Slot number must be positive");
        }
        if (allowedVehicleType == null) {
            throw new IllegalArgumentException("Allowed vehicle type cannot be null");
        }
    }

    public int getSlotNumber() {
        return slotNumber;
    }

    public VehicleType getAllowedVehicleType() {
        return allowedVehicleType;
    }

    public boolean isOccupied() {
        return isOccupied;
    }

    public Vehicle getParkedVehicle() {
        return parkedVehicle;
    }

    public void parkVehicle(Vehicle vehicle) {
        if (vehicle == null) {
            throw new IllegalArgumentException("Vehicle cannot be null");
        }
        if (isOccupied) {
            throw new IllegalStateException("Slot is already occupied");
        }
        if (!canPark(vehicle.getVehicleType())) {
            throw new IllegalArgumentException("Vehicle type not allowed in this slot");
        }
        this.parkedVehicle = vehicle;
        this.isOccupied = true;
    }

    public Vehicle unparkVehicle() {
        if (!isOccupied) {
            throw new IllegalStateException("Slot is already empty");
        }
        Vehicle vehicle = this.parkedVehicle;
        this.parkedVehicle = null;
        this.isOccupied = false;
        return vehicle;
    }

    public boolean canPark(VehicleType vehicleType) {
        return !isOccupied && allowedVehicleType == vehicleType;
    }
}

