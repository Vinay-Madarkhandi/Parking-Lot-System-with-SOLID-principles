package strategy;

import model.ParkingFloor;
import model.VehicleType;
import java.util.List;

/**
 * Strategy interface for different display operations
 * Follows Strategy Pattern and Open/Closed Principle
 */
public interface IDisplayStrategy {
    /**
     * Display information for a specific vehicle type across floors
     */
    void display(List<ParkingFloor> floors, VehicleType vehicleType);
}

