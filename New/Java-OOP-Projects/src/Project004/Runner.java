package project004;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Runner {

    public static void main(String[] args) {

        // POLYMORPHISM: Parent reference holds child objects
        List<Person> students = new ArrayList<>(
                Arrays.asList(

                        new Student("John", 14, 450, 500, 90),
                        new Student("Jane", 13, 380, 500, 85),
                        new Student("Joe", 12, 290, 500, 70),
                        new Student("Jill", 13, 180, 500, 60)
                )
        );

        System.out.println("\n===== STUDENT DETAILS =====");

        for (Person p : students) {
            System.out.println(p.toString());
        }

        // DASHBOARD
        System.out.println("\n===== DASHBOARD =====");

        double total = 0;
        Student topper = (Student) students.get(0);

        for (Person p : students) {

            Student s = (Student) p;

            total += s.calculatePerformance();

            if (s.calculatePerformance() > topper.calculatePerformance()) {
                topper = s;
            }
        }

        System.out.println("Total Students : " + students.size());
        System.out.println("Topper         : " + topper.getName());
        System.out.println("Highest Score  : " + topper.calculatePerformance());
        System.out.println("Average Score  : " + (total / students.size()));
    }
}