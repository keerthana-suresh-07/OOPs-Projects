package project002;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class EmployeeRunner {

    public static void main(String[] args) {

        // Create managers list
        List<Manager> managers =
                new ArrayList<>(

                        Arrays.asList(

                                new Manager(
                                        "John",
                                        "Smith",
                                        "john@gmail.com",
                                        1000.0,
                                        "IT",
                                        500.0,
                                        "Banking App",
                                        10,
                                        "Hybrid",
                                        25,
                                        3,
                                        200
                                ),

                                new Manager(
                                        "Jane",
                                        "Williams",
                                        "jane@gmail.com",
                                        2000.0,
                                        "HR",
                                        600.0,
                                        "HR Portal",
                                        8,
                                        "WFH",
                                        30,
                                        2,
                                        250
                                ),

                                new Manager(
                                        "Joe",
                                        "Johnson",
                                        "joe@gmail.com",
                                        3000.0,
                                        "IT",
                                        700.0,
                                        "AI Chatbot",
                                        15,
                                        "Office",
                                        40,
                                        5,
                                        300
                                )
                        )
                );

        // Print all managers
        System.out.println(
                "\n========== MANAGER DETAILS =========="
        );

        for (Manager manager : managers) {

            System.out.println(
                    manager.toString()
            );
        }

        // Dashboard
        System.out.println(
                "\n========== DASHBOARD =========="
        );

        System.out.println(
                "Total Managers : "
                        + managers.size()
        );

        // Highest paid manager
        Manager highestPaid =
                managers.get(0);

        double totalSalary = 0;

        for (Manager manager : managers) {

            totalSalary +=
                    manager.calculateNetSalary();

            if (manager.calculateNetSalary()
                    > highestPaid.calculateNetSalary()) {

                highestPaid = manager;
            }
        }

        double averageSalary =
                totalSalary / managers.size();

        System.out.println(
                "Highest Paid Manager : "
                        + highestPaid.getFirstName()
        );

        System.out.println(
                "Highest Net Salary   : "
                        + highestPaid.calculateNetSalary()
        );

        System.out.println(
                "Average Net Salary   : "
                        + averageSalary
        );
    }
}