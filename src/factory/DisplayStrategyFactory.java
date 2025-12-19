package factory;

import strategy.IDisplayStrategy;
import strategy.FreeCountDisplayStrategy;
import strategy.FreeSlotsDisplayStrategy;
import strategy.OccupiedSlotsDisplayStrategy;

/**
 * Factory for creating display strategies
 * Follows Factory Pattern and Open/Closed Principle
 */
public class DisplayStrategyFactory {
    
    public enum DisplayType {
        FREE_COUNT,
        FREE_SLOTS,
        OCCUPIED_SLOTS
    }
    
    /**
     * Creates appropriate display strategy based on type
     */
    public static IDisplayStrategy createStrategy(DisplayType type) {
        switch (type) {
            case FREE_COUNT:
                return new FreeCountDisplayStrategy();
            case FREE_SLOTS:
                return new FreeSlotsDisplayStrategy();
            case OCCUPIED_SLOTS:
                return new OccupiedSlotsDisplayStrategy();
            default:
                throw new IllegalArgumentException("Unknown display type: " + type);
        }
    }
    
    /**
     * Creates strategy from string input
     */
    public static IDisplayStrategy createStrategyFromString(String displayType) {
        switch (displayType.toLowerCase()) {
            case "free_count":
                return createStrategy(DisplayType.FREE_COUNT);
            case "free_slots":
                return createStrategy(DisplayType.FREE_SLOTS);
            case "occupied_slots":
                return createStrategy(DisplayType.OCCUPIED_SLOTS);
            default:
                throw new IllegalArgumentException("Unknown display type: " + displayType);
        }
    }
}

