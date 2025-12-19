package exception;

/**
 * Custom exception for parking lot operations
 * Follows clean code principle of explicit error handling
 */
public class ParkingException extends Exception {
    public ParkingException(String message) {
        super(message);
    }

    public ParkingException(String message, Throwable cause) {
        super(message, cause);
    }
}

