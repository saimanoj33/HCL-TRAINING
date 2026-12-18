import java.util.ArrayList;
import java.util.List;

/**
 * Order Management practice exercise using OOP and item aggregation.
 */
public class OrderManagement {
    record OrderItem(String productName, int quantity, double unitPrice) {
        double subtotal() {
            return quantity * unitPrice;
        }
    }

    static class Order {
        private final int orderId;
        private final String customerName;
        private final List<OrderItem> items = new ArrayList<>();

        public Order(int orderId, String customerName) {
            this.orderId = orderId;
            this.customerName = customerName;
        }

        public void addItem(OrderItem item) {
            items.add(item);
        }

        public double calculateTotal() {
            double total = 0.0;
            for (OrderItem item : items) {
                total += item.subtotal();
            }
            return total;
        }

        public void printInvoice() {
            System.out.println("Order #" + orderId + " | Customer: " + customerName);
            for (OrderItem item : items) {
                System.out.printf("  %-18s x%d  @ %.2f = %.2f%n",
                        item.productName(), item.quantity(), item.unitPrice(), item.subtotal());
            }
            System.out.printf("Total Payable: %.2f%n", calculateTotal());
        }
    }

    public static void main(String[] args) {
        Order order = new Order(501, "Saimanoj");
        order.addItem(new OrderItem("Mechanical Keyboard", 1, 3499.00));
        order.addItem(new OrderItem("USB-C Hub", 2, 1199.00));
        order.printInvoice();
    }
}
