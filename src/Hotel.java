import java.util.ArrayList;
import java.util.List;
import java.io.*;
import java.util.Scanner;

// Manages all rooms and bookings
public class Hotel {
    private List<Room> rooms = new ArrayList<>();
    private List<Reservation> reservations = new ArrayList<>();

    // Adds the rooms and loads old bookings
    public Hotel(){
        rooms.add(new Room(101,Room.Category.STANDARD,1500));
        rooms.add(new Room(102, Room.Category.STANDARD, 1500));
        rooms.add(new Room(201, Room.Category.DELUXE, 2500));
        rooms.add(new Room(202, Room.Category.DELUXE, 2500));
        rooms.add(new Room(301, Room.Category.SUITE, 4000));
        rooms.add(new Room(302, Room.Category.SUITE, 4000));
    }
    // Shows all free rooms
    public void showAvailableRooms(){
        for(Room room : rooms){
            if(room.isAvailable()){
                System.out.println("Available room: "+room);
            }
        }
    }
    // Shows free rooms of one category
    private Room findRoom(int roomNumber){
        for(Room room: rooms){
            if(room.getRoomNumber() == roomNumber){
                return room;
            }
        }
        return null;
    }
    // Books a room after payment
    public void bookRoom(String guestName, int roomNumber, int nights, Scanner sc){
        Room room = findRoom(roomNumber);
         if(room == null){
             System.out.println("Room not found");
             return;
         }
         if(! room.isAvailable()){
             System.out.println("Room already booked");
             return;
         }
        if (nights <= 0) {
            System.out.println("Nights must be at least 1");
            return;
        }
        // Payment
        System.out.print("Pay Rs." + (nights * room.getPricePerNight()) + " now? (yes/no): ");
        if (!sc.nextLine().trim().equalsIgnoreCase("yes")) {
            System.out.println("Payment cancelled");
            return;
        }
        // Create and save the booking
        String bookingId = "B" + roomNumber;
        Reservation reservation = new Reservation(bookingId, guestName, room, nights);
        reservations.add(reservation);
        room.setAvailable(false);
        saveBookings();
        System.out.println("Booked: " + reservation);
    }
    // Cancels a booking using its ID
    public void cancelBooking(String bookingId){
        for(Reservation reservation : reservations){
            if(reservation.getBookingId().equalsIgnoreCase(bookingId)){
                reservation.getRoom().setAvailable(true);
                reservations.remove(reservation);
                System.out.println("Booking cancelled");
                return;
            }
        }
        System.out.println("Booking not found");
    }

    // Shows all bookings
    public void showBookings() {
        if (reservations.isEmpty()) {
            System.out.println("No bookings yet");
        }
        for (Reservation reservation : reservations) {
            System.out.println(reservation);
        }
    }
    // Writes all bookings to a file
    public void saveBookings(){
        try(PrintWriter writer = new PrintWriter("bookings.txt")){
            for(Reservation r: reservations){
                writer.println((r.getBookingId() + "," +r.getGuestName() +","
                +r.getRoom().getRoomNumber()+","+r.getNumOfNights()));
            }
        }catch (IOException e){
            System.out.println("Could not save bookings");
        }
    }
    // Reads bookings from the file at startup
    private void loadBookings() {
        try (Scanner file = new Scanner(new File("bookings.txt"))) {
            while (file.hasNextLine()) {
                String[] p = file.nextLine().split(",");
                Room room = findRoom(Integer.parseInt(p[2]));
                reservations.add(new Reservation(p[0], p[1], room, Integer.parseInt(p[3])));
                room.setAvailable(false);
            }
        } catch (FileNotFoundException e) {
            System.out.println("No saved bookings yet");
        }
    }
    public void searchRooms(String type) {
        for (Room room : rooms) {
            if (room.isAvailable() && room.getCategory().name().equalsIgnoreCase(type)) {
                System.out.println(room);
            }
        }
    }
}
