import java.io.*;
import java.util.*;

class Reservation {
    private String customerName;
    private String roomType;
    private int roomNumber;
    private int nights;

    public Reservation(String customerName, String roomType, int roomNumber, int nights) {
        this.customerName = customerName;
        this.roomType = roomType;
        this.roomNumber = roomNumber;
        this.nights = nights;
    }

    public String getCustomerName() {
        return customerName;
    }

    public int getRoomNumber() {
        return roomNumber;
    }

    public String toString() {
        return String.format("%-15s %-10s %-10d %-5d", customerName, roomType, roomNumber, nights);
    }
}

public class HotelReservationSystem {
    static ArrayList<Reservation> reservations = new ArrayList<>();
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        loadReservations();

        while (true) {
            System.out.println("\n===== HOTEL RESERVATION SYSTEM =====");
            System.out.println("1. Add Reservation");
            System.out.println("2. View All Reservations");
            System.out.println("3. Search Reservation");
            System.out.println("4. Cancel Reservation");
            System.out.println("5. Save & Exit");
            System.out.print("Choose an option: ");

            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1 -> addReservation();
                case 2 -> viewReservations();
                case 3 -> searchReservation();
                case 4 -> cancelReservation();
                case 5 -> {
                    saveReservations();
                    System.out.println("Exiting... All reservations saved.");
                    return;
                }
                default -> System.out.println("Invalid option. Try again.");
            }
        }
    }

    // Add new reservation
    static void addReservation() {
        System.out.print("Enter customer name: ");
        String name = sc.nextLine();

        System.out.print("Enter room type (Single/Double/Deluxe): ");
        String roomType = sc.nextLine();

        System.out.print("Enter room number: ");
        int roomNo = sc.nextInt();

        System.out.print("Enter number of nights: ");
        int nights = sc.nextInt();
        sc.nextLine();

        reservations.add(new Reservation(name, roomType, roomNo, nights));
        System.out.println("✅ Reservation added successfully!");
    }

    // View all reservations
    static void viewReservations() {
        if (reservations.isEmpty()) {
            System.out.println("No reservations found.");
            return;
        }

        System.out.println("\n===== CURRENT RESERVATIONS =====");
        System.out.printf("%-15s %-10s %-10s %-5s%n", "Customer", "RoomType", "RoomNo", "Nights");
        for (Reservation r : reservations) {
            System.out.println(r);
        }
    }

    // Search reservation by customer name
    static void searchReservation() {
        System.out.print("Enter customer name to search: ");
        String name = sc.nextLine();
        boolean found = false;

        for (Reservation r : reservations) {
            if (r.getCustomerName().equalsIgnoreCase(name)) {
                System.out.println("\nReservation Found:");
                System.out.println(r);
                found = true;
            }
        }

        if (!found) System.out.println("No reservation found for " + name);
    }

    // Cancel reservation by room number
    static void cancelReservation() {
        System.out.print("Enter room number to cancel: ");
        int roomNo = sc.nextInt();
        sc.nextLine();

        Iterator<Reservation> it = reservations.iterator();
        boolean removed = false;

        while (it.hasNext()) {
            Reservation r = it.next();
            if (r.getRoomNumber() == roomNo) {
                it.remove();
                removed = true;
                System.out.println("Reservation for Room " + roomNo + " cancelled.");
            }
        }

        if (!removed) System.out.println("No reservation found for that room.");
    }

    // Save to file
    static void saveReservations() {
        try (FileWriter fw = new FileWriter("reservations.txt")) {
            for (Reservation r : reservations) {
                fw.write(r.getCustomerName() + "," + r.getRoomNumber() + "\n");
            }
        } catch (IOException e) {
            System.out.println("Error saving file: " + e.getMessage());
        }
    }

    // Load from file
    static void loadReservations() {
        File file = new File("reservations.txt");
        if (!file.exists()) return;

        try (Scanner reader = new Scanner(file)) {
            while (reader.hasNextLine()) {
                String[] parts = reader.nextLine().split(",");
                if (parts.length == 2) {
                    String name = parts[0];
                    int roomNo = Integer.parseInt(parts[1]);
                    reservations.add(new Reservation(name, "Unknown", roomNo, 1));
                }
            }
        } catch (Exception e) {
            System.out.println("Error loading reservations: " + e.getMessage());
        }
    }
}

