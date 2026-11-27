public class Vehicle {
    private String vehicleNum;
    private String vehicleType;
    private String ownerName;
    private String ownerContact;

    public Vehicle(String vehicleNum, String vehicleType, String ownerName, String ownerContact) {
        this.vehicleNum = vehicleNum;
        this.vehicleType = vehicleType;
        this.ownerName = ownerName;
        this.ownerContact = ownerContact;
    }

    public void getVehicleDetails() {
        IO.println("Plate Number: " + this.vehicleNum);
        IO.println("Vehicle Type: " + this.vehicleType);
        IO.println("Owner: " + this.ownerName);
        IO.println("Owner Contact: " + this.ownerContact);
        IO.println("\n");
    }
}
