package Week_4;
import java.util.List;

public class Order {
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
