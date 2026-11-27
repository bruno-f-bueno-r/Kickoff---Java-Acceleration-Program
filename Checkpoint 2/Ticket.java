import java.time.LocalDateTime;

public class Ticket {
    int ticketID;
    LocalDateTime entryTime;
    LocalDateTime exitTime;
    String ticketStatus;
    int duration;

    public Ticket(int ticketID, LocalDateTime entryTime, int duration) {
        this.ticketID = ticketID;
        this.entryTime = entryTime;
        this.ticketStatus = "Open";
        this.duration = duration;
    }

    public Ticket(int ticketID, LocalDateTime entryTime, LocalDateTime exitTime, int duration) {
        this.ticketID = ticketID;
        this.entryTime = entryTime;
        this.exitTime = exitTime;
        this.ticketStatus = "Open";
        this.duration = duration;
    }

    public void getTicketDetails() {
        IO.println("Ticket ID: " + ticketID);
        IO.println("Entry Time: " + entryTime);
        IO.println("Exit Time: " + exitTime);
        IO.println("Duration: " + duration);
        IO.println("\n");
    }

    public void setExitTime(LocalDateTime date) {
        this.exitTime = date;
    }
}
