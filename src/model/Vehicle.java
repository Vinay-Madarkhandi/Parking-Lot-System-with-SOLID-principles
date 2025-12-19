package model;

/**
 * Immutable Vehicle entity
 * Follows clean code principles with proper validation
 */
public class Vehicle {
    private final String vehicleNumber;
    private final VehicleType vehicleType;
    private final String vehicleColor;

    public Vehicle(VehicleType vehicleType, String vehicleNumber, String vehicleColor) {
        validateInputs(vehicleType, vehicleNumber, vehicleColor);
        this.vehicleType = vehicleType;
        this.vehicleNumber = vehicleNumber;
        this.vehicleColor = vehicleColor;
    }
    
    private void validateInputs(VehicleType vehicleType, String vehicleNumber, String vehicleColor) {
        if (vehicleType == null) {
            throw new IllegalArgumentException("Vehicle type cannot be null");
        }
        if (vehicleNumber == null || vehicleNumber.trim().isEmpty()) {
            throw new IllegalArgumentException("Vehicle number cannot be null or empty");
        }
        if (vehicleColor == null || vehicleColor.trim().isEmpty()) {
            throw new IllegalArgumentException("Vehicle color cannot be null or empty");
        }
    }

    public String getVehicleNumber() {
        return vehicleNumber;
    }

    public VehicleType getVehicleType() {
        return vehicleType;
    }

    public String getVehicleColor() {
        return vehicleColor;
    }
}

