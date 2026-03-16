import java.util.HashMap;

/**
 * Book My Stay App - Use Case 4: Room Search & Availability Check
 *
 * This use case enables guests to view available rooms and their details
 * without modifying system state, reinforcing safe data access and clear
 * separation of responsibilities.
 *
 * @author Your Name
 * @version 4.0
 */
public class UseCase4RoomSearch {

    /**
     * Main method - Entry point of the application
     * @param args Command line arguments
     */
    public static void main(String[] args) {
        // Welcome message
        System.out.println("Welcome to Book My Stay App - Hotel Booking System v4.0");
        System.out.println("================================================================");

        // Create room objects
        Room[] rooms = {
            new SingleRoom(),
            new DoubleRoom(),
            new SuiteRoom()
        };

        // Create centralized inventory
        RoomInventory inventory = new RoomInventory();

        // Initialize availability (including some unavailable rooms for demonstration)
        inventory.initializeAvailability("Single", 10);
        inventory.initializeAvailability("Double", 0); // No double rooms available
        inventory.initializeAvailability("Suite", 3);

        // Create search service for read-only access
        SearchService searchService = new SearchService(inventory, rooms);

        // Perform room search and display available rooms
        System.out.println("\nAvailable Rooms for Booking:");
        System.out.println("----------------------------");
        searchService.displayAvailableRooms();

        // Verify inventory state remains unchanged
        System.out.println("\nInventory State Verification:");
        System.out.println("-----------------------------");
        System.out.println("Single rooms available: " + inventory.getAvailability("Single"));
        System.out.println("Double rooms available: " + inventory.getAvailability("Double"));
        System.out.println("Suite rooms available: " + inventory.getAvailability("Suite"));

        System.out.println("\nThank you for using Book My Stay App!");
    }
}

/**
 * SearchService class handles read-only room search operations
 */
class SearchService {
    private RoomInventory inventory;
    private Room[] rooms;

    /**
     * Constructor for SearchService
     * @param inventory The room inventory
     * @param rooms Array of room objects
     */
    public SearchService(RoomInventory inventory, Room[] rooms) {
        this.inventory = inventory;
        this.rooms = rooms;
    }

    /**
     * Display available rooms with their details
     * Read-only operation - does not modify inventory
     */
    public void displayAvailableRooms() {
        boolean foundAvailable = false;

        for (Room room : rooms) {
            int availability = inventory.getAvailability(room.getType());

            // Only display rooms with availability > 0
            if (availability > 0) {
                foundAvailable = true;
                System.out.println(room.getType() + " Room:");
                System.out.println("  - Beds: " + room.getBeds());
                System.out.println("  - Size: " + room.getSize() + " sq ft");
                System.out.println("  - Price per night: $" + room.getPrice());
                System.out.println("  - Available: " + availability + " rooms");
                System.out.println();
            }
        }

        if (!foundAvailable) {
            System.out.println("No rooms are currently available.");
        }
    }
}

/**
 * RoomInventory class responsible for managing room availability
 */
class RoomInventory {
    private HashMap<String, Integer> availability;

    /**
     * Constructor initializes the HashMap
     */
    public RoomInventory() {
        availability = new HashMap<>();
    }

    /**
     * Initialize availability for a room type
     * @param roomType The type of room
     * @param count Initial available count
     */
    public void initializeAvailability(String roomType, int count) {
        availability.put(roomType, count);
    }

    /**
     * Get current availability for a room type
     * @param roomType The type of room
     * @return Available count, 0 if not found
     */
    public int getAvailability(String roomType) {
        return availability.getOrDefault(roomType, 0);
    }

    /**
     * Update availability for a room type
     * @param roomType The type of room
     * @param newCount New available count
     */
    public void updateAvailability(String roomType, int newCount) {
        availability.put(roomType, newCount);
    }
}

/**
 * Abstract Room class representing a generalized hotel room concept
 */
abstract class Room {
    protected int beds;
    protected double size;
    protected double price;
    protected String type;

    /**
     * Constructor for Room
     * @param beds Number of beds
     * @param size Room size in square feet
     * @param price Price per night
     * @param type Room type
     */
    public Room(int beds, double size, double price, String type) {
        this.beds = beds;
        this.size = size;
        this.price = price;
        this.type = type;
    }

    // Getters
    public int getBeds() { return beds; }
    public double getSize() { return size; }
    public double getPrice() { return price; }
    public String getType() { return type; }
}

/**
 * Single Room class extending Room
 */
class SingleRoom extends Room {
    public SingleRoom() {
        super(1, 250.0, 100.0, "Single");
    }
}

/**
 * Double Room class extending Room
 */
class DoubleRoom extends Room {
    public DoubleRoom() {
        super(2, 350.0, 150.0, "Double");
    }
}

/**
 * Suite Room class extending Room
 */
class SuiteRoom extends Room {
    public SuiteRoom() {
        super(2, 500.0, 250.0, "Suite");
    }
}