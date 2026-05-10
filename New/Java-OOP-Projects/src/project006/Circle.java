package project006;

public class Circle implements Shape {

    // Auto ID generation
    private static int counter = 101;

    private String shapeId;
    private String color;
    private String material;

    private double radius;

    public Circle(double radius,
                  String color,
                  String material) {

        this.shapeId = "SH" + counter++;

        this.radius = radius;
        this.color = color;
        this.material = material;
    }

    @Override
    public double area() {
        return Math.PI * radius * radius;
    }

    @Override
    public double perimeter() {
        return 2 * Math.PI * radius;
    }

    @Override
    public void resize(double factor) {
        radius = radius * factor;
    }

    @Override
    public void displayInfo() {

        System.out.println("\n===== Circle =====");
        System.out.println("--------------------------------");

        System.out.println("Shape ID   : " + shapeId);
        System.out.println("Color      : " + color);
        System.out.println("Material   : " + material);

        System.out.println("Area       : " + area());

        System.out.println("Perimeter  : "
                + perimeter());

        System.out.println("Radius     : " + radius);
    }
}
