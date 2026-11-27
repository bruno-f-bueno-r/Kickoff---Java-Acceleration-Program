void main() {
    ParkingLot parkingLot = new ParkingLot();
    int option;
    do {
        IO.println("-------- Parking Lot --------");
        IO.println("1. Allocate Spot");
        IO.println("2. Release Spot");
        IO.println("3. Display list of occupied spots");
        IO.println("4. Display all payments details");
        IO.println("5. Display all tickets details");
        IO.println("6. Exit");
        option = Integer.parseInt(IO.readln("Enter an option: "));
        IO.println("\n");
        switch (option) {
            case 1:
                parkingLot.allocateSpot();
                break;
            case 2:
                parkingLot.releaseSpot();
                break;
            case 3:
                parkingLot.display_occupied_spots();
                break;
            case 4:
                parkingLot.get_payments();
                break;
            // calculateAverageSalary()
            case 5:
                parkingLot.get_tickets();
                break;
            case 6:
                IO.println("See you later!");
                break;
            default:
                IO.println("Error! The option must be between 1 - 6");
        }
        IO.println("");
    } while(option != 6);
}