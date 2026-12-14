package Week_4;

public class CryptoPayment implements Validation {
    @Override
    public void makePayment(Order order) {
        IO.println("Charging crypto wallet...");
    }
}
