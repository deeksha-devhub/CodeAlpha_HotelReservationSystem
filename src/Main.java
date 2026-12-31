import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Hotel hotel = new Hotel();
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n1. Show rooms");
            System.out.println("2. Book room");
            System.out.println("3. Cancel booking");
            System.out.println("4. View bookings");
            System.out.println("5. Exit");
            System.out.println("6. Search by category");
            int choice = readNumber(sc, "Enter choice: ");

            // Repeat the menu until Exit
            switch (choice) {
                case 1:
                    hotel.showAvailableRooms();
                    break;
                case 2:
                    System.out.print("Guest name: ");
                    String name = sc.nextLine();
                    int roomNumber = readNumber(sc, "Room number: ");
                    int nights = readNumber(sc, "Nights: ");
                    hotel.bookRoom(name, roomNumber, nights, sc);
                    break;
                case 3:
                    System.out.print("Booking ID: ");
                    hotel.cancelBooking(sc.nextLine().trim());
                    break;
                case 4:
                    hotel.showBookings();
                    break;
                case 5:
                    return;
                case 6:
                    System.out.print("Category (Standard/Deluxe/Suite): ");
                    hotel.searchRooms(sc.nextLine().trim());
                    break;
                default:
                    System.out.println("Invalid choice");
            }
        }
    }

    // Asks again until a whole number is typed
    private static int readNumber(Scanner sc, String message) {
        while (true) {
            System.out.print(message);
            try {
                return Integer.parseInt(sc.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Please enter a number");
            }
        }
    }
}


