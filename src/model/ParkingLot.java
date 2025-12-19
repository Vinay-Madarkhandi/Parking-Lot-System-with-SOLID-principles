package model;

import constants.ParkingConstants;
import exception.ParkingException;
import service.IParkingLot;
import service.ITicketService;
import service.TicketLocation;
import strategy.IDisplayStrategy;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Main ParkingLot class implementing IParkingLot interface
 * Follows Single Responsibility Principle and Dependency Inversion Principle
 */
public class ParkingLot implements IParkingLot {
    private final String parkingLotId;
    private final List<ParkingFloor> floors;
    private final Map<String, Ticket> activeTickets;
    private final ITicketService ticketService;

    public ParkingLot(String parkingLotId, int numberOfFloors, int slotsPerFloor, ITicketService ticketService) {
        validateInputs(parkingLotId, numberOfFloors, slotsPerFloor);
        this.parkingLotId = parkingLotId;
        this.floors = new ArrayList<>();
        this.activeTickets = new HashMap<>();
        this.ticketService = ticketService;
        
        initializeFloors(numberOfFloors, slotsPerFloor);
    }
    
    private void validateInputs(String parkingLotId, int numberOfFloors, int slotsPerFloor) {
        if (parkingLotId == null || parkingLotId.trim().isEmpty()) {
            throw new IllegalArgumentException("Parking lot ID cannot be null or empty");
        }
        if (numberOfFloors <= 0) {
            throw new IllegalArgumentException("Number of floors must be positive");
        }
        if (slotsPerFloor <= 0) {
            throw new IllegalArgumentException("Slots per floor must be positive");
        }
    }
    
    private void initializeFloors(int numberOfFloors, int slotsPerFloor) {
        for (int i = 1; i <= numberOfFloors; i++) {
            floors.add(new ParkingFloor(i, slotsPerFloor));
        }
    }

    @Override
    public String getParkingLotId() {
        return parkingLotId;
    }

    @Override
    public int getNumberOfFloors() {
        return floors.size();
    }

    @Override
    public Ticket parkVehicle(Vehicle vehicle) throws ParkingException {
        if (vehicle == null) {
            throw new ParkingException("Vehicle cannot be null");
        }
        
        // Find the first available slot (lowest floor, lowest slot number)
        for (ParkingFloor floor : floors) {
            ParkingSlot slot = floor.findAvailableSlot(vehicle.getVehicleType());
            if (slot != null) {
                try {
                    slot.parkVehicle(vehicle);
                    Ticket ticket = ticketService.generateTicket(
                        parkingLotId, 
                        floor.getFloorNumber(), 
                        slot.getSlotNumber(), 
                        vehicle
                    );
                    activeTickets.put(ticket.getTicketId(), ticket);
                    return ticket;
                } catch (Exception e) {
                    throw new ParkingException("Failed to park vehicle: " + e.getMessage(), e);
                }
            }
        }
        throw new ParkingException(ParkingConstants.PARKING_LOT_FULL);
    }

    @Override
    public Vehicle unparkVehicle(String ticketId) throws ParkingException {
        if (ticketId == null || ticketId.trim().isEmpty()) {
            throw new ParkingException("Ticket ID cannot be null or empty");
        }
        
        Ticket ticket = activeTickets.get(ticketId);
        if (ticket == null) {
            throw new ParkingException(ParkingConstants.INVALID_TICKET);
        }

        // Use ticket service to parse location
        TicketLocation location = ticketService.parseTicketLocation(ticketId);
        int floorNumber = location.getFloorNumber();
        int slotNumber = location.getSlotNumber();

        if (floorNumber < 1 || floorNumber > floors.size()) {
            throw new ParkingException("Invalid floor number in ticket");
        }

        ParkingFloor floor = floors.get(floorNumber - 1);
        ParkingSlot slot = floor.getSlot(slotNumber);

        if (slot == null) {
            throw new ParkingException("Invalid slot number in ticket");
        }
        
        if (!slot.isOccupied()) {
            throw new ParkingException("Slot is not occupied");
        }

        try {
            Vehicle vehicle = slot.unparkVehicle();
            activeTickets.remove(ticketId);
            return vehicle;
        } catch (Exception e) {
            throw new ParkingException("Failed to unpark vehicle: " + e.getMessage(), e);
        }
    }

    @Override
    public void displayInformation(VehicleType vehicleType, IDisplayStrategy displayStrategy) {
        if (vehicleType == null) {
            throw new IllegalArgumentException("Vehicle type cannot be null");
        }
        if (displayStrategy == null) {
            throw new IllegalArgumentException("Display strategy cannot be null");
        }
        displayStrategy.display(floors, vehicleType);
    }
}

