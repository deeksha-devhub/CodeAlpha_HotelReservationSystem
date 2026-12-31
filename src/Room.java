public class Room {
    public enum Category{
        STANDARD, DELUXE, SUITE;
    }
    private int roomNumber;
    private Category category;
    private double pricePerNight;
    private boolean available;

    public Room(int roomNumber, Category category, double pricePerNight){
        this.roomNumber = roomNumber;
        this.category = category;
        this.pricePerNight = pricePerNight;
        this.available = true;
    }
    // Getters: let other classes read the values
    public int getRoomNumber() {
        return roomNumber;
    }

    public Category getCategory() {
        return category;
    }

    public double getPricePerNight() {
        return pricePerNight;
    }

    public boolean isAvailable() {
        return available;
    }

    //Setter: changes when a room is booked or cancelled
    public void setAvailabile(boolean availabile){
        this.available = availabile;
    }

    @Override
    public String toString(){
        return "Room " + roomNumber + " | " + category
                + " | Rs." + pricePerNight
                + " | " + (available ? "Available" : "Booked");
    }
}
