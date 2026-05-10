package project003;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class EmployeeRunner {

    public static void main(String[] args) {

        List<Manager> managers =
                new ArrayList<>(

                        Arrays.asList(

                                new Manager(
                                        "John",
                                        "Smith",
                                        "john@gmail.com",
                                        10000,
                                        6,
                                        "Active",
                                        2,
                                        "12-06-2019",
                                        "IT",
                                        2000,
                                        45,
                                        50,
                                        4.8
                                ),

                                new Manager(
                                        "Jane",
                                        "Williams",
                                        "jane@gmail.com",
                                        9000,
                                        3,
                                        "On Leave",
                                        5,
                                        "10-01-2022",
                                        "HR",
                                        1500,
                                        30,
                                        50,
                                        4.1
                                ),

                                new Manager(
                                        "Joe",
                                        "Johnson",
                                        "joe@gmail.com",
                                        12000,
                                        7,
                                        "Active",
                                        1,
                                        "05-03-2018",
                                        "IT",
                                        2500,
                                        48,
                                        50,
                                        4.9
                                )
                        )
                );

        // Print Manager Details
        System.out.println(
                "\n========== MANAGER DETAILS =========="
        );

        managers.forEach(
                manager ->
                        System.out.println(manager)
        );

        // Dashboard
        System.out.println(
                "\n========== DASHBOARD =========="
        );

        System.out.println(
                "Total Managers : "
                        + managers.size()
        );

        // Top Performer
        Manager topPerformer =
                managers.get(0);

        for (Manager manager : managers) {

            if (manager.getPerformanceRating()
                    > topPerformer.getPerformanceRating()) {

                topPerformer = manager;
            }
        }

        System.out.println(
                "Top Performer  : "
                        + topPerformer.getFirstName()
        );

        System.out.println(
                "Highest Rating : "
                        + topPerformer.getPerformanceRating()
        );
    }
}