import java.time.LocalDateTime;

public class Payment {
    private int ticketID;
    private double amount;
    private int transactionID;
    private LocalDateTime paymentTime;

    public Payment(int ticketID, double amount, int transactionID, LocalDateTime paymentTime) {
        this.ticketID = ticketID;
        this.amount = amount;
        this.transactionID = transactionID;
        this.paymentTime = paymentTime;
    }

    public void getPaymentDetails() {
        IO.println("Ticket ID: " + ticketID);
        IO.println("Amount: $" + String.format("%.2f", amount));
        IO.println("Transaction ID: " + transactionID);
        IO.println("Payment Date: " + paymentTime);
        IO.println("\n");
    }
}
