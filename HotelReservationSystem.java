import java.util.ArrayList;
import java.util.Scanner;

class Room {

    int roomNumber;
    String roomType;
    double price;
    boolean booked;

    Room(int roomNumber, String roomType, double price) {
        this.roomNumber = roomNumber;
        this.roomType = roomType;
        this.price = price;
        this.booked = false;
    }
}

class Booking {

    static int counter = 1000;

    int bookingId;
    String customerName;
    String phoneNumber;
    String email;

    Room room;
    int days;

    Booking(String customerName,
            String phoneNumber,
            String email,
            Room room,
            int days) {

        this.bookingId = ++counter;
        this.customerName = customerName;
        this.phoneNumber = phoneNumber;
        this.email = email;
        this.room = room;
        this.days = days;
    }
}

public class HotelReservationSystem {

    static Scanner sc = new Scanner(System.in);

    static ArrayList<Room> rooms = new ArrayList<>();
    static ArrayList<Booking> bookings = new ArrayList<>();
    static double totalRevenue = 0;

    public static void main(String[] args) {

        initializeRooms();

        int choice;

        do {

            System.out.println("\n===== HOTEL RESERVATION SYSTEM =====");
            System.out.println("1. View Rooms");
            System.out.println("2. Book Room");
            System.out.println("3. Cancel Booking");
            System.out.println("4. View Bookings");
            System.out.println("5. Search Customer");
            System.out.println("6. Generate Bill");
            System.out.println("7. Hotel Statistics");
            System.out.println("8. Exit");

            System.out.print("Enter Choice: ");
            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:
                    viewRooms();
                    break;

                case 2:
                    bookRoom();
                    break;

                case 3:
                    cancelBooking();
                    break;

                case 4:
                    viewBookings();
                    break;

                case 5:
                    searchCustomer();
                    break;

                case 6:
                    generateBill();
                    break;

                case 7:
                    hotelStatistics();
                    break;

                case 8:
                    System.out.println("Thank You!");
                    break;

                default:
                    System.out.println("Invalid Choice");
            }

        } while (choice != 8);
    }

    static void initializeRooms() {

        rooms.add(new Room(101, "Single", 1000));
        rooms.add(new Room(102, "Single", 1000));

        rooms.add(new Room(201, "Double", 2000));
        rooms.add(new Room(202, "Double", 2000));

        rooms.add(new Room(301, "Deluxe", 3500));
        rooms.add(new Room(302, "Deluxe", 3500));

        rooms.add(new Room(401, "Suite", 5000));
    }

    static void viewRooms() {

        System.out.println("\nAvailable Rooms:");

        for (Room room : rooms) {

            System.out.println(
                    room.roomNumber +
                            " | " + room.roomType +
                            " | ₹" + room.price +
                            " | " +
                            (room.booked ? "Booked" : "Available"));
        }
    }

    static void bookRoom() {

        System.out.print("Enter Customer Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Phone Number: ");
        String phone = sc.nextLine();

        System.out.print("Enter Email: ");
        String email = sc.nextLine();

        System.out.print("Enter Room Number: ");
        int roomNo = sc.nextInt();

        System.out.print("Enter Number of Days: ");
        int days = sc.nextInt();

        for (Room room : rooms) {

            if (room.roomNumber == roomNo) {

                if (room.booked) {
                    System.out.println("Room already booked!");
                    return;
                }

                room.booked = true;

                bookings.add(
                        new Booking(
                                name,
                                phone,
                                email,
                                room,
                                days));

                System.out.println("Booking Successful!");
                System.out.println("Booking ID: "
                        + Booking.counter);

                return;
            }
        }

        System.out.println("Room not found!");
    }

    static void viewBookings() {

        if (bookings.isEmpty()) {
            System.out.println("No bookings found.");
            return;
        }

        for (Booking b : bookings) {

            System.out.println(
                    "Booking ID: " + b.bookingId +
                            " | Customer: " + b.customerName +
                            " | Room: " + b.room.roomNumber +
                            " | Days: " + b.days);
        }
    }

    static void cancelBooking() {

        System.out.print("Enter Booking ID: ");
        int id = sc.nextInt();

        for (int i = 0; i < bookings.size(); i++) {

            if (bookings.get(i).bookingId == id) {

                bookings.get(i).room.booked = false;

                System.out.println(
                        "Room "
                                + bookings.get(i).room.roomNumber
                                + " is now available.");

                bookings.remove(i);

                System.out.println(
                        "Booking Cancelled Successfully!");

                return;
            }
        }

        System.out.println("Booking ID not found!");
    }

    static void searchCustomer() {

        System.out.print("Enter Customer Name: ");
        String name = sc.nextLine();

        for (Booking b : bookings) {

            if (b.customerName
                    .equalsIgnoreCase(name)) {

                System.out.println(
                        "Customer Found!");

                System.out.println(
                        "Room Number: "
                                + b.room.roomNumber);

                System.out.println(
                        "Room Type: "
                                + b.room.roomType);

                return;
            }
        }

        System.out.println("Customer not found!");
    }

    static void generateBill() {

        System.out.print("Enter Customer Name: ");
        String name = sc.nextLine();

        for (Booking b : bookings) {

            if (b.customerName.equalsIgnoreCase(name)) {

                double roomCharges = b.room.price * b.days;

                double gst = roomCharges * 0.18;

                double discount = 0;

                if (b.days >= 5) {
                    discount = roomCharges * 0.10;
                }

                double finalAmount = roomCharges +
                        gst -
                        discount;

                totalRevenue += finalAmount;

                System.out.println(
                        "\n==============================");

                System.out.println(
                        "        HOTEL RECEIPT");

                System.out.println(
                        "==============================");

                System.out.println(
                        "Booking ID : "
                                + b.bookingId);

                System.out.println(
                        "Customer   : "
                                + b.customerName);

                System.out.println(
                        "Phone      : "
                                + b.phoneNumber);

                System.out.println(
                        "Room No    : "
                                + b.room.roomNumber);

                System.out.println(
                        "Room Type  : "
                                + b.room.roomType);

                System.out.println(
                        "Days       : "
                                + b.days);

                System.out.println(
                        "Room Charge: ₹"
                                + roomCharges);

                System.out.println(
                        "GST (18%)  : ₹"
                                + gst);

                System.out.println(
                        "Discount   : ₹"
                                + discount);

                System.out.println(
                        "Final Bill : ₹"
                                + finalAmount);

                System.out.println(
                        "==============================");

                return;
            }
        }

        System.out.println("Customer not found!");
    }

    static void hotelStatistics() {

        int booked = 0;

        for (Room r : rooms) {

            if (r.booked)
                booked++;
        }

        System.out.println("\n===== HOTEL STATISTICS =====");

        System.out.println(
                "Total Rooms     : "
                        + rooms.size());

        System.out.println(
                "Booked Rooms    : "
                        + booked);

        System.out.println(
                "Available Rooms : "
                        + (rooms.size() - booked));

        System.out.println(
                "Revenue Generated : ₹"
                        + totalRevenue);
    }
}
