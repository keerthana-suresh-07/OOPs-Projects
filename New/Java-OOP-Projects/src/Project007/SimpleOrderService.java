package project007;

import java.util.ArrayList;
import java.util.List;

public class SimpleOrderService
        implements OrderService {

    // Order ID
    private static int counter = 101;

    // Dashboard
    private int totalOrders = 0;

    private double totalRevenue = 0;

    private List<String> orderedItems =
            new ArrayList<>();

    @Override
    public void placeOrder(CartItem cartItem) {

        String orderId = "ORD" + counter++;

        MenuItem item =
                cartItem.getMenuItem();

        int quantity =
                cartItem.getQuantity();

        double subtotal =
                cartItem.getTotalPrice();

        // GST 5%
        double gst = subtotal * 0.05;

        double finalAmount =
                subtotal + gst;

        // Dashboard update
        totalOrders++;

        totalRevenue += finalAmount;

        orderedItems.add(item.getName());

        // Order Status
        String status = "PLACED";

        // Bill
        System.out.println(
                "\n========== ORDER RECEIPT =========="
        );

        System.out.println(
                "Order ID      : "
                        + orderId
        );

        System.out.println(
                "Item Name     : "
                        + item.getName()
        );

        System.out.println(
                "Quantity      : "
                        + quantity
        );

        System.out.println(
                "Subtotal      : $"
                        + subtotal
        );

        System.out.println(
                "GST (5%)      : $"
                        + gst
        );

        System.out.println(
                "Final Amount  : $"
                        + finalAmount
        );

        System.out.println(
                "Order Status  : "
                        + status
        );
    }

    @Override
    public void showDashboard() {

        System.out.println(
                "\n========== RESTAURANT DASHBOARD =========="
        );

        System.out.println(
                "Total Orders  : "
                        + totalOrders
        );

        System.out.println(
                "Total Revenue : $"
                        + totalRevenue
        );

        // Most ordered item
        String mostOrdered = "";

        int maxCount = 0;

        for (String item : orderedItems) {

            int count = 0;

            for (String compare :
                    orderedItems) {

                if (item.equals(compare)) {
                    count++;
                }
            }

            if (count > maxCount) {

                maxCount = count;

                mostOrdered = item;
            }
        }

        System.out.println(
                "Most Ordered Item : "
                        + mostOrdered
        );
    }
}
