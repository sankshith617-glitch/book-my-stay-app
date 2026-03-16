/**
 * Book My Stay App - Use Case 2: Basic Room Types & Static Availability
 *
 * This use case introduces object modeling through inheritance and abstraction
 * before introducing data structures, allowing students to focus on domain design
 * rather than optimization.
 *
 * @author Your Name
 * @version 2.1
 */
public class UseCase2RoomInitialization {

    /**
     * Main method - Entry point of the application
     * @param args Command line arguments
     */
    public static void main(String[] args) {
        // Welcome message
        System.out.println("Welcome to Book My Stay App - Hotel Booking System v2.1");
        System.out.println("================================================================");

        // Create room objects
        Room singleRoom = new SingleRoom();
        Room doubleRoom = new DoubleRoom();
        Room suiteRoom = new SuiteRoom();

        // Static availability representation using simple variables
        int singleRoomAvailable = 10;
        int doubleRoomAvailable = 8;
        int suiteRoomAvailable = 3;

        // Display room details and availability
        System.out.println("\nRoom Types and Availability:");
        System.out.println("----------------------------");

        displayRoomInfo(singleRoom, singleRoomAvailable);
        displayRoomInfo(doubleRoom, doubleRoomAvailable);
        displayRoomInfo(suiteRoom, suiteRoomAvailable);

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