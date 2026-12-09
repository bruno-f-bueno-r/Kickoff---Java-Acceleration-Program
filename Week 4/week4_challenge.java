import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;
import java.time.LocalDateTime;
import java.util.List;

class Order {
    private List<OrderItem> items;
    private String customerEmail;
    private String country;
    private java.math.BigDecimal total;

    public List<OrderItem> getItems() { return items; }
    public String getCustomerEmail() { return customerEmail; }
    public String getCountry() { return country; }
    public java.math.BigDecimal getTotal() { return total; }

    public void setItems(List<OrderItem> items) { this.items = items; }
    public void setCustomerEmail(String e) { this.customerEmail = e; }
    public void setCountry(String c) { this.country = c; }
    public void setTotal(java.math.BigDecimal t) { this.total = t; }
}

class OrderItem {
    private String sku;
    private int quantity;

    public String getSku() { return sku; }
    public int getQuantity() { return quantity; }

    public void setSku(String sku) { this.sku = sku; }
    public void setQuantity(int q) { this.quantity = q; }
}

interface Validation {
    void makePayment(Order order) throws IOException, InterruptedException;
}
interface Shipping {
    void sendShippingInfo();
}

class CreditCardPayment implements Validation {
    @Override
    public void makePayment(Order order) throws IOException, InterruptedException {
        System.out.println("Charging credit card...");
        HttpClient http = HttpClient.newHttpClient();
        HttpRequest req = HttpRequest.newBuilder()
                .uri(URI.create("https://api.stripe.com/charge"))
                .POST(HttpRequest.BodyPublishers.ofString("amount=" + order.getTotal()))
                .build();
        http.send(req, HttpResponse.BodyHandlers.ofString());
    }
}

class PayPalPayment implements Validation {
    @Override
    public void makePayment(Order order) throws IOException, InterruptedException {
        IO.println("Charging PayPal...");
        HttpClient http = HttpClient.newHttpClient();
        HttpRequest req = HttpRequest.newBuilder()
                .uri(URI.create("https://api.paypal.com/pay"))
                .POST(HttpRequest.BodyPublishers.ofString("amount=" + order.getTotal())).build();
        http.send(req, HttpResponse.BodyHandlers.ofString());
    }
}

class CryptoPayment implements Validation {
    @Override
    public void makePayment(Order order) {
        IO.println("Charging crypto wallet...");
    }
}

class US_Shipping implements Shipping {
    @Override
    public void sendShippingInfo() {
        IO.println("Shipping via UPS, cost: 10");
    }
}

class UK_Shipping implements Shipping {
    @Override
    public void sendShippingInfo() {
        IO.println("Shipping via RoyalMail, cost: 15");
    }
}

class Global_Shipping implements Shipping {
    @Override
    public void sendShippingInfo() {
        IO.println("Shipping via DHL, cost: 30");
    }
}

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
        for(OrderItem item : order.items) {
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
    // Unit testing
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