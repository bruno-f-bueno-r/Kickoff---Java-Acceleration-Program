import java.time.LocalDateTime;

public class ParkingSpot {
    private int spotID;
    private int spotNum;
    private Vehicle spotVehicle;
    private String status;
    private Ticket ticket;

    public ParkingSpot(int spotID, int spotNum, Vehicle spotVehicle, String status, Ticket ticket) {
        this.spotID = spotID;
        this.spotNum = spotNum;
        this.spotVehicle = spotVehicle;
        this.status = status;
        this.ticket = ticket;
    }

    public void freeSpot() {
        this.status = "Available";
    }

    public int getID() {
        return this.spotID;
    }

    public Vehicle getVehicle() {
        return this.spotVehicle;
    }

    public Ticket getTicket() {
        return this.ticket;
    }
}
