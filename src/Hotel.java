import java.util.ArrayList;
import java.util.List;

public class Hotel {
    private List<Room> rooms = new ArrayList<>();
    private List<Reservation> reservations = new ArrayList<>();

    public Hotel(){
        rooms.add(new Room(101,Room.Category.STANDARD,1500));
        rooms.add(new Room(102, Room.Category.STANDARD, 1500));
        rooms.add(new Room(201, Room.Category.DELUXE, 2500));
        rooms.add(new Room(202, Room.Category.DELUXE, 2500));
        rooms.add(new Room(301, Room.Category.SUITE, 4000));
        rooms.add(new Room(302, Room.Category.SUITE, 4000));
    }
    public void showAvailableRooms(){
        for(Room room : rooms){
            if(room.isAvailable()){
                System.out.println("Available room: "+room);
            }
        }
    }
    private Room findRoom(int roomNumber){
        for(Room room: rooms){
            if(room.getRoomNumber() == roomNumber){
                return room;
            }
        }
        return null;
    }
    public void bookRoom(String guestName, int roomNumber, int nights){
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

        String bookingId = "B" + roomNumber;
        Reservation reservation = new Reservation(bookingId, guestName, room, nights);
        reservations.add(reservation);
        room.setAvailable(false);
        System.out.println("Booked: " + reservation);
    }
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
}
