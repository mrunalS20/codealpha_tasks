import java.util.*;
import java.io.*;

public class HotelSystem {

    static ArrayList<Room> rooms = new ArrayList<>();
    static Scanner sc = new Scanner(System.in);
    static final String FILE_NAME = "bookings.txt";

    public static void main(String[] args) {
        initializeRooms();

        while (true) {
            System.out.println("\n===== HOTEL BOOKING SYSTEM =====");
            System.out.println("1. View Available Rooms");
            System.out.println("2. Book Room");
            System.out.println("3. Cancel Booking");
            System.out.println("4. View Bookings");
            System.out.println("5. Exit");
            System.out.print("Choose option: ");

            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1 -> viewAvailableRooms();
                case 2 -> bookRoom();
                case 3 -> cancelBooking();
                case 4 -> viewBookings();
                case 5 -> {
                    System.out.println("Thank you for using the system!");
                    return;
                }
                default -> System.out.println("Invalid choice!");
            }
        }
    }

    static void initializeRooms() {
        rooms.add(new Room(101, "Standard", 2000));
        rooms.add(new Room(102, "Standard", 2000));
        rooms.add(new Room(201, "Deluxe", 3500));
        rooms.add(new Room(202, "Deluxe", 3500));
        rooms.add(new Room(301, "Suite", 6000));
    }

    static void viewAvailableRooms() {
        System.out.println("\nAvailable Rooms:");
        for (Room r : rooms) {
            if (r.isAvailable) {
                System.out.println("Room " + r.roomNumber +
                        " | " + r.category +
                        " | ₹" + r.price);
            }
        }
    }

    static void bookRoom() {
        System.out.print("Enter customer name: ");
        String name = sc.nextLine();

        viewAvailableRooms();
        System.out.print("Enter room number to book: ");
        int roomNo = sc.nextInt();
        sc.nextLine();

        for (Room r : rooms) {
            if (r.roomNumber == roomNo && r.isAvailable) {
                System.out.println("Amount to pay: ₹" + r.price);
                System.out.print("Confirm payment (yes/no): ");
                String confirm = sc.nextLine();

                if (confirm.equalsIgnoreCase("yes")) {
                    r.isAvailable = false;
                    saveBooking(new Booking(name, r.roomNumber, r.category, r.price));
                    System.out.println("Booking successful!");
                } else {
                    System.out.println("Payment cancelled.");
                }
                return;
            }
        }
        System.out.println("Room not available.");
    }

    static void cancelBooking() {
        System.out.print("Enter room number to cancel: ");
        int roomNo = sc.nextInt();
        sc.nextLine();

        File inputFile = new File(FILE_NAME);
        File tempFile = new File("temp.txt");

        boolean found = false;

        try (BufferedReader br = new BufferedReader(new FileReader(inputFile));
             PrintWriter pw = new PrintWriter(new FileWriter(tempFile))) {

            String line;
            while ((line = br.readLine()) != null) {
                if (!line.contains("," + roomNo + ",")) {
                    pw.println(line);
                } else {
                    found = true;
                }
            }
        } catch (IOException e) {
            System.out.println("Error cancelling booking.");
        }

        inputFile.delete();
        tempFile.renameTo(inputFile);

        for (Room r : rooms) {
            if (r.roomNumber == roomNo) {
                r.isAvailable = true;
            }
        }

        System.out.println(found ? "Booking cancelled successfully." : "Booking not found.");
    }

    static void viewBookings() {
        System.out.println("\n--- Booking Details ---");
        try (BufferedReader br = new BufferedReader(new FileReader(FILE_NAME))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] data = line.split(",");
                System.out.println("Name: " + data[0] +
                        ", Room: " + data[1] +
                        ", Category: " + data[2] +
                        ", Paid: ₹" + data[3]);
            }
        } catch (IOException e) {
            System.out.println("No bookings found.");
        }
    }

    static void saveBooking(Booking booking) {
        try (PrintWriter pw = new PrintWriter(new FileWriter(FILE_NAME, true))) {
            pw.println(booking);
        } catch (IOException e) {
            System.out.println("Error saving booking.");
        }
    }
}
