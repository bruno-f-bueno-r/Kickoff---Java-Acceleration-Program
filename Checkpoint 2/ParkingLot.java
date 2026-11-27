import java.time.LocalDateTime;
import java.util.ArrayList;

public class ParkingLot {
    private ArrayList<ParkingSpot> occupied_spots = new ArrayList<>();
    private ArrayList<Ticket> tickets = new ArrayList<>();
    private ArrayList<Payment> payments = new ArrayList<>();
    int id = 0;
    private int av_spots = 500;
    double base_price = 30;

    public void allocateSpot() {
        if(av_spots > 0) {
            IO.println("List of allowed vehicles:");
            IO.println("1. Motorcycle");
            IO.println("2. Car");
            IO.println("3. Truck");
            int option = Integer.parseInt(IO.readln("Enter your vehicle type (1 - 3): "));
            String plate = IO.readln("Enter the plate number: ");
            String name = IO.readln("Enter your name: ");
            String contact = IO.readln("Enter your contact number: ");
            int hours = Integer.parseInt(IO.readln("How many hours do you want to stay? "));
            IO.println("\n");
            double total_price = 0;
            String type = "";
            if(option == 1) {
                total_price = (base_price * hours) * 2;
                type = "Motorcycle";
            }
            else if(option == 2) {
                total_price = (base_price * hours) * 3;
                type = "Car";
            }
            else if(option == 3) {
                total_price = (base_price * hours) * 4;
                type = "Truck";
            }

            Vehicle vehicle = new Vehicle(plate, type, name, contact);
            Ticket ticket = new Ticket(++id, LocalDateTime.now(), hours);
            Payment payment = new Payment(id, total_price, id, LocalDateTime.now());
            ParkingSpot spot = new ParkingSpot(id, id, vehicle, "Occupied", ticket);
            occupied_spots.add(spot);
            tickets.add(ticket);
            payments.add(payment);
            av_spots--;
            IO.println("The parking spot was successfully assigned! ID: " + spot.getID());
        }
        else IO.println("All spaces are occupied\n");
    }

    public void releaseSpot() {
        int id = Integer.parseInt(IO.readln("Enter the ID of the parking spot to release: "));
        for(ParkingSpot spot : occupied_spots) {
            if(spot.getID() == id) {
                occupied_spots.remove(spot);
                spot.freeSpot();
                spot.getTicket().setExitTime(LocalDateTime.now());
                IO.println("The parking spot was successfully deleted!");
                break;
            }
        }
    }

    public void display_occupied_spots() {
        for(ParkingSpot spot : occupied_spots) {
            IO.println("ID: " + spot.getID());
            spot.getVehicle().getVehicleDetails();
        }
    }

    public void get_payments() {
        for(Payment payment : payments) {
            payment.getPaymentDetails();
        }
    }

    public void get_tickets() {
        for(Ticket ticket : tickets) {
            ticket.getTicketDetails();
        }
    }
}
