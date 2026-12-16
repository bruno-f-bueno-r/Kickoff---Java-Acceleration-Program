package Week_6;

public class Order {
    private int id;
    private String priority;
    private String customerName;
    private double discount;
    private double unit_price;
    private double shipping_cost;
    private String product_name;
    private String product_category;
    private String order_date;
    private String country;
    private int quantity;
    private double total;

    public Order(int id, String priority, String customerName, double discount,
                 double unit_price, double shipping_cost, String product_name,
                 String product_category, String order_date, String country, int quantity) {
        this.id = id;
        this.priority = priority;
        this.customerName = customerName;
        this.discount = discount;
        this.unit_price = unit_price;
        this.shipping_cost = shipping_cost;
        this.product_name = product_name;
        this.product_category = product_category;
        this.order_date = order_date;
        this.country = country;
        this.quantity = quantity;
        // Apply discounts and calculate totals
        this.total = ((unit_price * (1 - discount)) * quantity) + shipping_cost;
    }

    public int getID() { return this.id; };
    public String getPriority() { return this.priority; };
    public String getCustomerName() { return this.customerName; };
    public double getDiscount() { return this.discount; };
    public double getUnitPrice() { return this.unit_price; };
    public double getShippingCost() { return this.shipping_cost; };
    public String getProductName() { return this.product_name; };
    public String getProductCategory() { return this.product_category; };
    public String getOrderDate() { return this.order_date; };
    public String getCountry() { return this.country; };
    public int getQuantity() { return this.quantity; };
    public double getTotal() { return this.total; };
}