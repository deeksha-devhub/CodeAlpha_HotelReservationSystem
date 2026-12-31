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
}
