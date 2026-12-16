import Week_6.Order;
import Week_6.OrderNotFoundException;

void print_info(Order result) {
    IO.println("- Priority: " + result.getPriority());
    IO.println("- Customer Name: " + result.getCustomerName());
    IO.println("- Product Name: " + result.getProductName());
    IO.println("- Product Category: " + result.getProductCategory());
    IO.println("- Order Date: " + result.getOrderDate());
    IO.println("- Country: " + result.getCountry());
    IO.println("- Unit Price: $" + result.getUnitPrice());
    IO.println("- Shipping Cost: $" + result.getShippingCost());
    IO.println("- Applied Discount: " + String.format("%.2f", result.getDiscount() * 100) + "%");
    IO.println("- Quantity: " + result.getQuantity());
    IO.println("- Total: $" + String.format("%.2f", result.getTotal()));
    IO.println("\n");
}

void search_ID(List<Order> orders) throws OrderNotFoundException {
    int search_id = Integer.parseInt(IO.readln("Enter the ID to search: "));
    List<Order> order_result = orders.stream().filter(order -> order.getID() == search_id).toList();
    if(order_result.isEmpty()) throw new OrderNotFoundException("Order with ID " + search_id + " wasn't found in database");  // Checked Exception
    else {
        Order result = order_result.getFirst();
        IO.println("\n");
        IO.println("The requested order has the following data:");
        print_info(result);
    }
}

void search_term(List<Order> orders, List<Order> result, String search_term, String error_msg, String result_msg) throws OrderNotFoundException {
    if(result.isEmpty()) throw new OrderNotFoundException(error_msg);  // Checked Exception
    else {
        IO.println("\n");
        IO.println(result_msg);
        for(Order order : result) {
            print_info(order);
        }
    }
}

void main() throws IOException, OrderNotFoundException {
    // Read orders
    List<Order> orders = new ArrayList<>();
    try (BufferedReader br = new BufferedReader(new FileReader("src/Week_6/orders.csv"))) {
        String line;
        int i = 0;
        while ((line = br.readLine()) != null) {
            if(i != 0) {
                List<String> values = Arrays.asList(line.split(","));
                Order order = new Order(Integer.parseInt(values.getFirst()),
                        values.get(1), values.get(6), Double.parseDouble(values.get(2)), Double.parseDouble(values.get(3)),
                        Double.parseDouble(values.get(4)), values.get(12), values.get(9), values.get(18),
                        values.get(14), Integer.parseInt(values.get(21)));
                orders.add(order);
            }
            i++;
        }
    }
    catch (IOException e) {
        throw new IOException(e);
    }

    int option;
    do {
        IO.println("-------- Order System --------");
        IO.println("1. Search by ID");
        IO.println("2. Search by specified client");
        IO.println("3. Search by priority");
        IO.println("4. Search by product category");
        IO.println("5. Search by country");
        IO.println("6. Exit");
        option = Integer.parseInt(IO.readln("Enter an option (1 - 6): "));
        String search_term;
        List<Order> result;
        switch(option) {
            // Search by ID
            case 1:
                search_ID(orders);
                break;
            // Search by customer
            case 2:
                search_term = IO.readln("Enter the customer's name to search their orders: ").toLowerCase(Locale.ROOT);
                result = orders.stream().filter(order -> order.getCustomerName().toLowerCase(Locale.ROOT).equals(search_term)).toList();
                search_term(orders, result, search_term, "Orders belonging to " + search_term.toUpperCase(Locale.ROOT) + " don't appear on the database", "Orders belonging to " + search_term.toUpperCase(Locale.ROOT) + " are the following:");
                break;
            // Search by priority
            case 3:
                search_term = IO.readln("Enter the priority to search their orders: ").toLowerCase(Locale.ROOT);
                result = orders.stream().filter(order -> order.getPriority().toLowerCase(Locale.ROOT).equals(search_term)).toList();
                search_term(orders, result, search_term, "Orders of " + search_term.toUpperCase(Locale.ROOT) + " priority don't appear on the database", search_term.toUpperCase(Locale.ROOT) + " priority orders are the following:");
                break;
            // Search by product category
            case 4:
                search_term = IO.readln("Enter the product category to search their orders: ").toLowerCase(Locale.ROOT);
                result = orders.stream().filter(order -> order.getProductCategory().toLowerCase(Locale.ROOT).equals(search_term)).toList();
                search_term(orders, result, search_term, "Orders with products of category " + search_term.toUpperCase(Locale.ROOT) + " don't appear on the database", "Orders with products of category " + search_term.toUpperCase(Locale.ROOT) + " are the following:");
                break;
            // Search by country
            case 5:
                search_term = IO.readln("Enter the country to search their orders: ").toLowerCase(Locale.ROOT);
                result = orders.stream().filter(order -> order.getCountry().toLowerCase(Locale.ROOT).equals(search_term)).toList();
                search_term(orders, result, search_term, "Orders from " + search_term.toUpperCase(Locale.ROOT) + " don't appear on the database", "Orders from " + search_term.toUpperCase(Locale.ROOT) + " are the following:");
                break;
            // Exit
            case 6:
                IO.println("See you next time!");
                break;
            default:
                IO.println("Enter a number between 1 - 6");
        }
    } while(option != 6);
}