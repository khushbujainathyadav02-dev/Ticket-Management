package dec8;
import java.util.HashMap;
import java.util.InputMismatchException;
import java.util.Map;
import java.util.Scanner;

// Custom Exceptions
class TicketNotFoundException extends Exception {
    public TicketNotFoundException(String message) {
        super(message);
    }
}

class DuplicateTicketException extends Exception {
    public DuplicateTicketException(String message) {
        super(message);
    }
}

class InvalidTicketPriceException extends Exception {
    public InvalidTicketPriceException(String message) {
        super(message);
    }
}

// Ticket Class
class Ticket {
    int ticketId;
    String passengerName;
    String trainName;
    String source;
    String destination;
    double ticketPrice;

    Ticket(int ticketId, String passengerName,
           String trainName, String source,
           String destination, double ticketPrice) {

        this.ticketId = ticketId;
        this.passengerName = passengerName;
        this.trainName = trainName;
        this.source = source;
        this.destination = destination;
        this.ticketPrice = ticketPrice;
    }

    void display() {
        System.out.println("Ticket ID: " + ticketId);
        System.out.println("Passenger Name: " + passengerName);
        System.out.println("Train Name: " + trainName);
        System.out.println("Source: " + source);
        System.out.println("Destination: " + destination);
        System.out.println("Ticket Price: " + ticketPrice);
        System.out.println("----------------------------");
    }
}

// Main Class
public class TickectManagement{

    static HashMap<Integer, Ticket> tickets =
            new HashMap<>();

    static Scanner sc = new Scanner(System.in);

    // Add Ticket
    static void addTicket()
            throws DuplicateTicketException,
                   InvalidTicketPriceException {

        System.out.print("Enter Ticket ID: ");
        int id = sc.nextInt();
        sc.nextLine();

        if (tickets.containsKey(id)) {
            throw new DuplicateTicketException(
                    "Ticket ID already exists!");
        }

        System.out.print("Enter Passenger Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Train Name: ");
        String train = sc.nextLine();

        System.out.print("Enter Source: ");
        String source = sc.nextLine();

        System.out.print("Enter Destination: ");
        String destination = sc.nextLine();

        System.out.print("Enter Ticket Price: ");
        double price = sc.nextDouble();

        if (price <= 0) {
            throw new InvalidTicketPriceException(
                    "Ticket price must be greater than zero!");
        }

        Ticket t = new Ticket(id, name, train,
                              source, destination, price);

        tickets.put(id, t);

        System.out.println("Ticket booked successfully!");
    }

    // Display All Tickets
    static void displayTickets() {

        if (tickets.isEmpty()) {
            System.out.println("No tickets available!");
            return;
        }

        for (Map.Entry<Integer, Ticket> entry :
                tickets.entrySet()) {

            entry.getValue().display();
        }
    }

    // Search Ticket
    static void searchTicket()
            throws TicketNotFoundException {

        System.out.print("Enter Ticket ID: ");
        int id = sc.nextInt();

        if (!tickets.containsKey(id)) {
            throw new TicketNotFoundException(
                    "Ticket not found!");
        }

        tickets.get(id).display();
    }

    // Update Ticket
    static void updateTicket()
            throws TicketNotFoundException,
                   InvalidTicketPriceException {

        System.out.print("Enter Ticket ID: ");
        int id = sc.nextInt();
        sc.nextLine();

        if (!tickets.containsKey(id)) {
            throw new TicketNotFoundException(
                    "Ticket not found!");
        }

        Ticket t = tickets.get(id);

        System.out.print("Enter New Passenger Name: ");
        t.passengerName = sc.nextLine();

        System.out.print("Enter New Train Name: ");
        t.trainName = sc.nextLine();

        System.out.print("Enter New Source: ");
        t.source = sc.nextLine();

        System.out.print("Enter New Destination: ");
        t.destination = sc.nextLine();

        System.out.print("Enter New Ticket Price: ");
        double price = sc.nextDouble();

        if (price <= 0) {
            throw new InvalidTicketPriceException(
                    "Invalid ticket price!");
        }

        t.ticketPrice = price;

        System.out.println("Ticket updated successfully!");
    }

    // Delete Ticket
    static void deleteTicket()
            throws TicketNotFoundException {

        System.out.print("Enter Ticket ID: ");
        int id = sc.nextInt();

        if (!tickets.containsKey(id)) {
            throw new TicketNotFoundException(
                    "Ticket not found!");
        }

        tickets.remove(id);

        System.out.println("Ticket cancelled successfully!");
    }

    // Search By Train Name
    static void searchByTrain() {

        sc.nextLine();

        System.out.print("Enter Train Name: ");
        String train = sc.nextLine();

        boolean found = false;

        for (Ticket t : tickets.values()) {

            if (t.trainName.equalsIgnoreCase(train)) {
                t.display();
                found = true;
            }
        }

        if (!found) {
            System.out.println(
                    "No tickets found for this train!");
        }
    }

    // Main Method
    public static void main(String[] args) {

        int choice = 0;

        do {
            try {
                System.out.println(
                        "\n===== RAILWAY TICKET MANAGEMENT SYSTEM =====");

                System.out.println("1. Book Ticket");
                System.out.println("2. Display All Tickets");
                System.out.println("3. Search Ticket");
                System.out.println("4. Update Ticket");
                System.out.println("5. Cancel Ticket");
                System.out.println("6. Search By Train Name");
                System.out.println("7. Exit");

                System.out.print("Enter Choice: ");
                choice = sc.nextInt();

                switch (choice) {

                    case 1:
                        addTicket();
                        break;

                    case 2:
                        displayTickets();
                        break;

                    case 3:
                        searchTicket();
                        break;

                    case 4:
                        updateTicket();
                        break;

                    case 5:
                        deleteTicket();
                        break;

                    case 6:
                        searchByTrain();
                        break;

                    case 7:
                        System.out.println("Thank you!");
                        break;

                    default:
                        System.out.println("Invalid choice!");
                }

            } catch (TicketNotFoundException |
                     DuplicateTicketException |
                     InvalidTicketPriceException e) {

                System.out.println("Error: " + e.getMessage());

            } catch (InputMismatchException e) {

                System.out.println(
                        "Please enter valid input!");
                sc.nextLine();

            } catch (Exception e) {

                System.out.println(
                        "Error: " + e.getMessage());
                sc.nextLine();
            }

        } while (choice != 7);

        sc.close();
    }
}
