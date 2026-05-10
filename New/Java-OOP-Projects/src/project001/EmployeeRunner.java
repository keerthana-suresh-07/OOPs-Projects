package project001;

import java.util.ArrayList;
import java.util.List;

public class EmployeeRunner {

    public static void main(String[] args) {

        // Employee List
        List<Employee> employees = new ArrayList<>(

                List.of(

                        new Employee(
                                "John",
                                "Smith",
                                "john@gmail.com",
                                "IT",
                                5000,
                                4.8,
                                25,
                                2,
                                1
                        ),

                        new Employee(
                                "Jane",
                                "Williams",
                                "jane@gmail.com",
                                "HR",
                                6000,
                                4.3,
                                24,
                                1,
                                2
                        ),

                        new Employee(
                                "Joe",
                                "Johnson",
                                "joe@gmail.com",
                                "Finance",
                                7000,
                                3.9,
                                23,
                                3,
                                1
                        ),

                        new Employee(
                                "Jill",
                                "Anderson",
                                "jill@gmail.com",
                                "Sales",
                                8000,
                                4.7,
                                26,
                                1,
                                0
                        )

                )

        );

        // Apply salary hike
        for (Employee employee : employees) {
            employee.applySalaryHike(10);
        }

        // Display employee details
        System.out.println("\n=========== EMPLOYEE DETAILS ===========");

        for (Employee employee : employees) {
            System.out.println(employee);
        }

        // Dashboard
        System.out.println("\n=========== DASHBOARD ===========");

        System.out.println("Total Employees : " + employees.size());

        // Highest salary employee
        Employee highestSalaryEmployee = employees.get(0);

        double totalSalary = 0;

        for (Employee employee : employees) {

            totalSalary += employee.getSalary();

            if (employee.getSalary() >
                    highestSalaryEmployee.getSalary()) {

                highestSalaryEmployee = employee;
            }
        }

        // Average salary
        double averageSalary = totalSalary / employees.size();

        System.out.println("Highest Salary Employee : "
                + highestSalaryEmployee.getFirstName());

        System.out.println("Highest Salary : $"
                + String.format("%.2f",
                highestSalaryEmployee.getSalary()));

        System.out.println("Average Salary : $"
                + String.format("%.2f", averageSalary));

        // Search employee by department
        System.out.println("\nEmployees in IT Department:");

        for (Employee employee : employees) {

            if (employee.getDepartment().equalsIgnoreCase("IT")) {

                System.out.println(employee.getEmployeeId()
                        + " - "
                        + employee.getFirstName());
            }
        }
    }
}