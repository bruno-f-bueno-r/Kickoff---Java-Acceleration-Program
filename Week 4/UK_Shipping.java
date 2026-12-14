package Week_4;

public class UK_Shipping implements Shipping {
    @Override
    public void sendShippingInfo() {
        IO.println("Shipping via RoyalMail, cost: 15");
    }
}
