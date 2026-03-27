import java.util.ArrayList;

public class Order {
    private int orderNumber;
    private CafeCustomer customer;
    private ArrayList<MenuItem> items;
    private boolean paid;
    private static int nextOrderNumber = 1;

    public Order(CafeCustomer customer) {
        this.customer = customer;
        this.items = new ArrayList<>();
        this.orderNumber = nextOrderNumber++;
        this.paid = false;
    }

    public void addItem(MenuItem item) {
        items.add(item);
    }

    public double calculateTotal() {
        double sum = 0;
        for (MenuItem item : items) {
            sum += item.getPrice();
        }
        return sum;
    }

    public int countItems() {
        return items.size();
    }

    public void markAsPaid() {
        this.paid = true;
    }

    public static int getNextOrderNumber() {
        return nextOrderNumber;
    }

    @Override
    public String toString() {
        String result = "Order #" + orderNumber + "\n";
        result += "Customer: " + customer.getFullData() + "\n";
        result += "Items:\n";

        for (MenuItem item : items) {
            result += " - " + item + "\n";
        }

        result += "Total: " + calculateTotal() + " PLN\n";
        result += "Status: " + (paid ? "PAID" : "NOT PAID");

        return result;
    }
}