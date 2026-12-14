package Week_4;

public class US_Shipping implements Shipping {
    @Override
    public void sendShippingInfo() {
        IO.println("Shipping via UPS, cost: 10");
    }
}