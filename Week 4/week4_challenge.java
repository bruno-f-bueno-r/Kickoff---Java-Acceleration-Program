import Week_4.Order;
import Week_4.OrderItem;
import Week_4.CreditCardPayment;
import Week_4.PayPalPayment;
import Week_4.CryptoPayment;
import Week_4.US_Shipping;
import Week_4.UK_Shipping;
import Week_4.Global_Shipping;
import java.io.IOException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;
import java.time.LocalDateTime;
import java.util.List;

public void orderValidation(Order order) {
    if (order == null) throw new RuntimeException("Order is null");
    if (order.getItems() == null || order.getItems().isEmpty())
        throw new RuntimeException("Order has no items");
    if (order.getCustomerEmail() == null ||
            !order.getCustomerEmail().contains("@"))
        throw new RuntimeException("Invalid email");
    for (OrderItem item : order.getItems()) {
        if (item.getQuantity() <= 0) throw new RuntimeException("Invalid quantity");
    }
}

public void orderPayment(Order order, String paymentType) throws IOException, InterruptedException {
    if (paymentType.toLowerCase(Locale.ROOT).equals("creditcard")) {
        CreditCardPayment credit = new CreditCardPayment();
        credit.makePayment(order);
    } else if (paymentType.toLowerCase(Locale.ROOT).equals("paypal")) {
        PayPalPayment paypal = new PayPalPayment();
        paypal.makePayment(order);
    } else if (paymentType.toLowerCase(Locale.ROOT).equals("crypto")) {
        CryptoPayment crypto = new CryptoPayment();
        crypto.makePayment(order);
    }
}

public void connectDatabase(Order order, String paymentType) throws SQLException {
    try (Connection conn = DriverManager.getConnection(
            "jdbc:sqlserver://prod;databaseName=Shop;user=sa;password=1234");
         Statement stmt = conn.createStatement()) {
        stmt.executeUpdate("INSERT INTO Orders (Email, Total) VALUES ('" + order.getCustomerEmail() + "', " + order.getTotal() + ")");
    }
}

public void sendEmail() {
    IO.println("Email sent...");
}

public void shipping(Order order) {
    if ("US".equals(order.getCountry())) {
        US_Shipping us = new US_Shipping();
        us.sendShippingInfo();
    } else if ("UK".equals(order.getCountry())) {
        UK_Shipping uk = new UK_Shipping();
        uk.sendShippingInfo();
    } else {
        Global_Shipping global = new Global_Shipping();
        global.sendShippingInfo();
    }
}

public void logging(Order order) {
    try {
        IO.println(LocalDateTime.now() + " Order placed for " +
                order.getCustomerEmail());
        for(OrderItem item : order.getItems()) {
            IO.println("- SKU: " + item.getSku());
            IO.println("- Quantity: " + item.getQuantity() + "\n");
        }
    } catch (RuntimeException e) {
        throw e;
    } catch (Exception e) {
        throw new RuntimeException("Order failed", e);
    }
}

void main() throws IOException, InterruptedException, SQLException {
    // Testing
    Order order = new Order();

    OrderItem item = new OrderItem();
    item.setQuantity(5);
    item.setSku("8UR20T");

    OrderItem item2 = new OrderItem();
    item2.setQuantity(2);
    item2.setSku("9GO2KG");

    List<OrderItem> items = new ArrayList<OrderItem>();
    items.add(item);
    items.add(item2);

    order.setCountry("US");
    order.setCustomerEmail("bruno.f.bueno@accenture.com");
    order.setItems(items);
    order.setTotal(new BigDecimal(300));

    String paymentType = IO.readln("Enter the payment type: ");
    orderValidation(order);
    orderPayment(order, paymentType);
//  connectDatabase(order, paymentType); Cannot be executed because of lacking database access
    sendEmail();
    shipping(order);
    logging(order);
}