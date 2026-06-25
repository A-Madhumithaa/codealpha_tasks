import java.io.*;
import java.util.*;
class Room {
    private int roomNumber;
    private String category;
    private double price;
    private boolean available;
    public Room(int roomNumber, String category, double price) {
        this.roomNumber = roomNumber;
        this.category = category;
        this.price = price;
        this.available = true;
    }
    public int getRoomNumber() {
        return roomNumber;
    }
    public String getCategory() {
        return category;
    }
    public double getPrice() {
        return price;
    }
    public boolean isAvailable() {
        return available;
    }
    public void setAvailable(boolean status) {
        available = status;
    }
    @Override
    public String toString() {
        return "Room No: " + roomNumber +
               " | Category: " + category +
               " | Price: ₹" + price +
               " | Available: " + available;
    }
}
class Reservation {
    private String customerName;
    private int roomNumber;
    private String category;
    private double amount;
    public Reservation(String customerName, int roomNumber,
                       String category, double amount) {
        this.customerName = customerName;
        this.roomNumber = roomNumber;
        this.category = category;
        this.amount = amount;
    }
    public String getCustomerName() {
        return customerName;
    }
    public int getRoomNumber() {
        return roomNumber;
    }
    @Override
    public String toString() {
        return "Customer: " + customerName +
               " | Room No: " + roomNumber +
               " | Category: " + category +
               " | Amount Paid: ₹" + amount;
    }
}
class Hotel {
    private ArrayList<Room> rooms = new ArrayList<>();
    private ArrayList<Reservation> reservations = new ArrayList<>();
    private final String FILE_NAME = "bookings.txt";

    public Hotel() {
        initializeRooms();
    }
    private void initializeRooms() {
        rooms.add(new Room(101, "Standard", 1500));
        rooms.add(new Room(102, "Standard", 1500));
        rooms.add(new Room(201, "Deluxe", 2500));
        rooms.add(new Room(202, "Deluxe", 2500));
        rooms.add(new Room(301, "Suite", 5000));
        rooms.add(new Room(302, "Suite", 5000));
    }
    public void searchRooms() {
        System.out.println("\nAvailable Rooms:");
        for (Room room : rooms) {
            if (room.isAvailable()) {
                System.out.println(room);
            }
        }
    }
    public void bookRoom(Scanner sc) {
        System.out.print("Enter Customer Name: ");
        String name = sc.nextLine();
        searchRooms();
        System.out.print("\nEnter Room Number to Book: ");
        int roomNo = sc.nextInt();
        sc.nextLine();
        for (Room room : rooms) {
            if (room.getRoomNumber() == roomNo &&
                room.isAvailable()) {
                System.out.println("\nPayment Amount: ₹" +  room.getPrice());
                System.out.print("Proceed Payment? (yes/no): ");
                String payment = sc.nextLine();
                if (payment.equalsIgnoreCase("yes")) {
                    room.setAvailable(false);
                    Reservation reservation =
                            new Reservation(
                                    name,
                                    room.getRoomNumber(),
                                    room.getCategory(),
                                    room.getPrice());
                    reservations.add(reservation);
                    saveBooking(reservation);
                    System.out.println(
                            "\nBooking Successful!");
                    System.out.println(reservation);
                } else {
                    System.out.println("Payment Cancelled.");
                }
                return;
            }
        }
        System.out.println("Room not available!");
    }
    public void cancelReservation(Scanner sc) {
        System.out.print(
                "Enter Room Number to Cancel: ");
        int roomNo = sc.nextInt();
        Reservation found = null;
        for (Reservation r : reservations) {
            if (r.getRoomNumber() == roomNo) {
                found = r;
                break;
            }
        }
        if (found != null) {
            reservations.remove(found);
            for (Room room : rooms) {
                if (room.getRoomNumber() == roomNo) {
                    room.setAvailable(true);
                    break;
                }
            }
            System.out.println(
                    "Reservation Cancelled Successfully!");
        } else {
            System.out.println(
                    "Reservation Not Found!");
        }
    }
    public void viewBookings() {
        if (reservations.isEmpty()) {
            System.out.println(
                    "No Reservations Available.");
            return;
        }
        System.out.println("\nBooking Details:");
        for (Reservation r : reservations) {
            System.out.println(r);
        }
    }
    private void saveBooking(
            Reservation reservation) {
        try {
            FileWriter fw =
                    new FileWriter(FILE_NAME, true);
            fw.write(reservation.toString()
                    + System.lineSeparator());
            fw.close();
        } catch (IOException e) {
            System.out.println(
                    "Error saving booking.");
        }
    }
    public void viewSavedBookings() {
        try {
            BufferedReader br =
                    new BufferedReader(
                            new FileReader(FILE_NAME));
            String line;
            System.out.println(
                    "\nSaved Booking Records:");

            while ((line = br.readLine()) != null) {
                System.out.println(line);
            }
            br.close();
        } catch (IOException e) {
            System.out.println(
                    "No booking file found.");
        }
    }
}
public class HotelReservationSystem {
        public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Hotel hotel = new Hotel();
        while (true) {
            System.out.println("\n===== HOTEL RESERVATION SYSTEM =====");
            System.out.println("1. Search Rooms");
            System.out.println("2. Book Room");
            System.out.println("3. Cancel Reservation");
            System.out.println("4. View Current Bookings");
            System.out.println("5. View Saved Booking Records");
            System.out.println("6. Exit");
            System.out.print("Enter Choice: ");
            int choice = sc.nextInt();
            sc.nextLine();
            switch (choice) {
                case 1:
                    hotel.searchRooms();
                    break;
                case 2:
                    hotel.bookRoom(sc);
                    break;
                case 3:
                    hotel.cancelReservation(sc);
                    break;
                case 4:
                    hotel.viewBookings();
                    break;
                case 5:
                    hotel.viewSavedBookings();
                    break;
                case 6:
                    System.out.println(
                            "Thank You for Using the System!");
                    sc.close();
                    System.exit(0);
                default:
                    System.out.println(
                            "Invalid Choice!");
            }
        }
    }
}