package Week_4;

public class Global_Shipping implements Shipping {
    @Override
    public void sendShippingInfo() {
        IO.println("Shipping via DHL, cost: 30");
    }
}
