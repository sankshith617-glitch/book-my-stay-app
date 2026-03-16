import java.util.LinkedList;
import java.util.Queue;

/**
 * Book My Stay App - Use Case 5: Booking Request (First-Come-First-Served)
 *
 * This use case handles multiple booking requests fairly by introducing
 * a request intake mechanism that preserves arrival order, reflecting
 * real-world booking behavior during peak demand.
 *
 * @author Your Name
 * @version 5.0
 */
public class UseCase5BookingRequestQueue {

    /**
     * Main method - Entry point of the application
     * @param args Command line arguments
     */
    public static void main(String[] args) {
        // Welcome message
        System.out.println("Welcome to Book My Stay App - Hotel Booking System v5.0");
        System.out.println("================================================================");

        // Create booking request queue
        Queue<Reservation> bookingQueue = new LinkedList<>();

        // Simulate guest booking requests (arriving in sequence)
        System.out.println("Processing Booking Requests:");
        System.out.println("---------------------------");

        // First request
        Reservation request1 = new Reservation("Alice Johnson", "Single");
        bookingQueue.add(request1);
        System.out.println("✓ Request added: " + request1.getGuestName() + " - " + request1.getRoomType() + " Room");

        // Second request
        Reservation request2 = new Reservation("Bob Smith", "Double");
        bookingQueue.add(request2);
        System.out.println("✓ Request added: " + request2.getGuestName() + " - " + request2.getRoomType() + " Room");

        // Third request
        Reservation request3 = new Reservation("Charlie Brown", "Suite");
        bookingQueue.add(request3);
        System.out.println("✓ Request added: " + request3.getGuestName() + " - " + request3.getRoomType() + " Room");

        // Fourth request (another single room)
        Reservation request4 = new Reservation("Diana Prince", "Single");
        bookingQueue.add(request4);
        System.out.println("✓ Request added: " + request4.getGuestName() + " - " + request4.getRoomType() + " Room");

        // Display current queue state
        System.out.println("\nCurrent Booking Request Queue (FIFO Order):");
        System.out.println("-------------------------------------------");
        System.out.println("Queue Size: " + bookingQueue.size() + " requests");
        System.out.println();

        int position = 1;
        for (Reservation reservation : bookingQueue) {
            System.out.println("Position " + position + ": " + reservation);
            position++;
        }

        // Demonstrate FIFO principle - peek at next request to be processed
        System.out.println("\nNext Request to Process (First in Queue):");
        System.out.println("----------------------------------------");
        Reservation nextRequest = bookingQueue.peek();
        if (nextRequest != null) {
            System.out.println(nextRequest);
            System.out.println("This request will be processed first (First-Come-First-Served)");
        }

        // Note: No inventory changes occur at this stage
        System.out.println("\nNote: Requests are queued for processing.");
        System.out.println("No room allocation or inventory updates have occurred yet.");

        System.out.println("\nThank you for using Book My Stay App!");
    }
}

/**
 * Reservation class represents a guest's booking request
 */
class Reservation {
    private String guestName;
    private String roomType;

    /**
     * Constructor for Reservation
     * @param guestName Name of the guest
     * @param roomType Type of room requested
     */
    public Reservation(String guestName, String roomType) {
        this.guestName = guestName;
        this.roomType = roomType;
    }

    /**
     * Get guest name
     * @return Guest name
     */
    public String getGuestName() {
        return guestName;
    }

    /**
     * Get room type
     * @return Room type
     */
    public String getRoomType() {
        return roomType;
    }

    /**
     * String representation of the reservation
     * @return Formatted string
     */
    @Override
    public String toString() {
        return guestName + " requesting " + roomType + " Room";
    }
}