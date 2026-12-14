package Week_4;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

public class PayPalPayment implements Validation {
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
