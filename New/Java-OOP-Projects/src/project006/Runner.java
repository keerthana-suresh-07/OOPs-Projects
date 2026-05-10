package project006;

import java.util.ArrayList;
import java.util.List;

public class Runner {

    public static void main(String[] args) {

        List<Shape> shapes = new ArrayList<>();

        // Add shapes
        shapes.add(
                new Circle(
                        5,
                        "Red",
                        "Plastic"
                )
        );

        shapes.add(
                new Rectangle(
                        5,
                        10,
                        "Blue",
                        "Steel"
                )
        );

        shapes.add(
                new Triangle(
                        3,
                        4,
                        5,
                        "Green",
                        "Wood"
                )
        );

        // Resize all shapes
        for (Shape shape : shapes) {
            shape.resize(1.5);
        }

        // Display details
        System.out.println(
                "\n========== SHAPE DETAILS =========="
        );

        for (Shape shape : shapes) {
            shape.displayInfo();
        }

        // Dashboard
        double totalArea = 0;

        Shape largestShape = shapes.get(0);

        for (Shape shape : shapes) {

            totalArea += shape.area();

            if (shape.area() >
                    largestShape.area()) {

                largestShape = shape;
            }
        }

        double averageArea =
                totalArea / shapes.size();

        System.out.println(
                "\n========== DASHBOARD =========="
        );

        System.out.println(
                "Total Shapes : "
                        + shapes.size()
        );

        System.out.println(
                "Largest Shape Area : "
                        + largestShape.area()
        );

        System.out.println(
                "Average Area : "
                        + averageArea
        );
    }
}