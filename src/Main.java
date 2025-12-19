import model.ParkingLot;
import command.CommandFactory;
import command.CreateParkingLotCommand;
import command.ICommand;
import constants.ParkingConstants;

import java.util.Scanner;

/**
 * Main entry point for the parking lot system
 * Follows Command Pattern to handle user input
 * Follows Single Responsibility Principle - only handles I/O and command routing
 */
public class Main {
    private static ParkingLot parkingLot = null;

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        while (scanner.hasNextLine()) {
            String line = scanner.nextLine().trim();
            
            if (line.isEmpty()) {
                continue;
            }
            
            if (line.equalsIgnoreCase("exit")) {
                scanner.close();
                return;
            }
            
            processCommand(line);
        }

        scanner.close();
    }

    /**
     * Processes a single command line
     */
    private static void processCommand(String line) {
        try {
            String[] parts = line.split("\\s+");
            
            ICommand command = CommandFactory.createCommand(parts, parkingLot);
            command.execute();
            
            // Update parking lot reference if it was a create command
            if (command instanceof CreateParkingLotCommand) {
                parkingLot = ((CreateParkingLotCommand) command).getParkingLot();
            }
            
        } catch (IllegalArgumentException e) {
            handleInvalidInput(e.getMessage());
        } catch (Exception e) {
            System.out.println("Error processing command: " + e.getMessage());
        }
    }

    /**
     * Handles invalid input with appropriate error messages
     */
    private static void handleInvalidInput(String errorMessage) {
        if (errorMessage.contains("Unknown command")) {
            System.out.println(ParkingConstants.INVALID_COMMAND);
        } else if (errorMessage.contains("Invalid command format")) {
            System.out.println("Invalid command format");
        } else if (errorMessage.contains("vehicle type")) {
            System.out.println("Invalid vehicle type");
        } else {
            System.out.println("Error: " + errorMessage);
        }
    }
}