import java.util.HashMap;

/**
 * Book My Stay App - Use Case 3: Centralized Room Inventory Management
 *
 * This use case introduces centralized inventory management by replacing
 * scattered availability variables with a single, consistent data structure,
 * demonstrating how HashMap solves real-world state management problems.
 *
 * @author Your Name
 * @version 3.1
 */
public class UseCase3InventorySetup {

    /**
     * Main method - Entry point of the application
     * @param args Command line arguments
     */
    public static void main(String[] args) {
        // Welcome message
        System.out.println("Welcome to Book My Stay App - Hotel Booking System v3.1");
        System.out.println("================================================================");

        // Create room objects
        Room singleRoom = new SingleRoom();
        Room doubleRoom = new DoubleRoom();
        Room suiteRoom = new SuiteRoom();

        // Create centralized inventory
        RoomInventory inventory = new RoomInventory();

        // Initialize availability using the inventory
        inventory.initializeAvailability(singleRoom.getType(), 10);
        inventory.initializeAvailability(doubleRoom.getType(), 8);
        inventory.initializeAvailability(suiteRoom.getType(), 3);

        // Display room details and availability
        System.out.println("\nRoom Types and Availability:");
        System.out.println("----------------------------");

        displayRoomInfo(singleRoom, inventory.getAvailability(singleRoom.getType()));
        displayRoomInfo(doubleRoom, inventory.getAvailability(doubleRoom.getType()));
        displayRoomInfo(suiteRoom, inventory.getAvailability(suiteRoom.getType()));

        // Demonstrate inventory update
        System.out.println("\nUpdating inventory - booking one Single room...");
        inventory.updateAvailability(singleRoom.getType(),
            inventory.getAvailability(singleRoom.getType()) - 1);

        System.out.println("\nUpdated Room Availability:");
        System.out.println("--------------------------");

        displayRoomInfo(singleRoom, inventory.getAvailability(singleRoom.getType()));
        displayRoomInfo(doubleRoom, inventory.getAvailability(doubleRoom.getType()));
        displayRoomInfo(suiteRoom, inventory.getAvailability(suiteRoom.getType()));

        System.out.println("\nThank you for using Book My Stay App!");
    }

    /**
     * Helper method to display room information
     * @param room The room object
     * @param available Number of rooms available
     */
    private static void displayRoomInfo(Room room, int available) {
        System.out.println(room.getType() + " Room:");
        System.out.println("  - Beds: " + room.getBeds());
        System.out.println("  - Size: " + room.getSize() + " sq ft");
        System.out.println("  - Price per night: $" + room.getPrice());
        System.out.println("  - Available: " + available + " rooms");
        System.out.println();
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

    /**
     * Display current inventory state
     */
    public void displayInventory() {
        System.out.println("Current Room Inventory:");
        for (String type : availability.keySet()) {
            System.out.println(type + ": " + availability.get(type) + " available");
        }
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