package Week_4;
import java.io.IOException;

interface Validation {
    void makePayment(Order order) throws IOException, InterruptedException;
}
