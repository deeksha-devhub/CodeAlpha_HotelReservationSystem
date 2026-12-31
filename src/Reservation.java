// Stores the details of one booking
public class Reservation {
    private String bookingId;
    private String guestName;
    private Room room;
    private int numOfNights;

    // Creates a new booking
    public Reservation(String bookingId, String guestName,
                       Room room, int numOfNights) {
        this.bookingId = bookingId;
        this.guestName = guestName;
        this.room = room;
        this.numOfNights = numOfNights;
    }

    public double getTotalAmount() {
        return numOfNights * room.getPricePerNight();
    }

    public String getBookingId() {
        return bookingId;
    }

    public String getGuestName() {
        return guestName;
    }

    public int getNumOfNights() {
        return numOfNights;
    }

    public Room getRoom() {
        return room;
    }

    @Override
    public String toString() {
        return "Booking " + bookingId
                + " | " + guestName
                + " | Room " + room.getRoomNumber()
                + " | Nights: " + numOfNights
                + " | Total: Rs." + getTotalAmount();

    }
}
