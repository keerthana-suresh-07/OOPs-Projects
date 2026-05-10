package project007;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Main {

    public static void main(String[] args) {

        List<MenuItem> menuItems =
                new ArrayList<>(

                        Arrays.asList(

                                new MenuItem(
                                        "Pizza",
                                        10.0
                                ),

                                new MenuItem(
                                        "Burger",
                                        15.0
                                ),

                                new MenuItem(
                                        "Pasta",
                                        20.0
                                ),

                                new MenuItem(
                                        "Fried Rice",
                                        25.0
                                ),

                                new MenuItem(
                                        "Chicken",
                                        30.0
                                )
                        )
                );

        // Display Menu
        System.out.println(
                "\n========== MENU =========="
        );

        menuItems.forEach(
                System.out::println
        );

        // Order service
        OrderService orderService =
                new SimpleOrderService();

        // Place orders
        orderService.placeOrder(
                new CartItem(
                        menuItems.get(0),
                        2
                )
        );

        orderService.placeOrder(
                new CartItem(
                        menuItems.get(1),
                        3
                )
        );

        orderService.placeOrder(
                new CartItem(
                        menuItems.get(0),
                        1
                )
        );

        orderService.placeOrder(
                new CartItem(
                        menuItems.get(4),
                        2
                )
        );

        // Dashboard
        orderService.showDashboard();
    }
}