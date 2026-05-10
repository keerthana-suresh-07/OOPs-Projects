package project006;

public class Triangle implements Shape {

    private static int counter = 301;

    private String shapeId;
    private String color;
    private String material;

    private double side1;
    private double side2;
    private double side3;

    public Triangle(double side1,
                    double side2,
                    double side3,
                    String color,
                    String material) {

        this.shapeId = "SH" + counter++;

        this.side1 = side1;
        this.side2 = side2;
        this.side3 = side3;

        this.color = color;
        this.material = material;
    }

    @Override
    public double area() {

        double s = perimeter() / 2;

        return Math.sqrt(
                s * (s - side1)
                        * (s - side2)
                        * (s - side3)
        );
    }

    @Override
    public double perimeter() {
        return side1 + side2 + side3;
    }

    @Override
    public void resize(double factor) {

        side1 *= factor;
        side2 *= factor;
        side3 *= factor;
    }

    @Override
    public void displayInfo() {

        System.out.println("\n===== Triangle =====");
        System.out.println("--------------------------------");

        System.out.println("Shape ID   : " + shapeId);
        System.out.println("Color      : " + color);
        System.out.println("Material   : " + material);

        System.out.println("Area       : " + area());

        System.out.println("Perimeter  : "
                + perimeter());

        System.out.println("Side 1     : " + side1);

        System.out.println("Side 2     : " + side2);

        System.out.println("Side 3     : " + side3);
    }
}