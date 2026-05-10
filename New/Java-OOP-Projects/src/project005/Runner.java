package project005;

import java.util.*;

public class Runner {

    public static void main(String[] args) {

        List<Shape> shapes = new ArrayList<>();

        shapes.add(new Circle(5));
        shapes.add(new Rectangle(5, 10));

        System.out.println("===== SHAPE DETAILS =====");

        Shape largest = shapes.get(0);
        double totalArea = 0;

        for (Shape s : shapes) {

            System.out.println("------------------");
            System.out.println("Shape ID  : " + s.getShapeId());
            System.out.println("Area      : " + s.area());
            System.out.println("Perimeter : " + s.perimeter());

            totalArea += s.area();

            if (s.area() > largest.area()) {
                largest = s;
            }
        }

        System.out.println("\n===== DASHBOARD =====");
        System.out.println("Total Shapes   : " + shapes.size());
        System.out.println("Largest Shape  : " + largest.getShapeId());
        System.out.println("Max Area       : " + largest.area());
        System.out.println("Avg Area       : " + (totalArea / shapes.size()));
    }
}