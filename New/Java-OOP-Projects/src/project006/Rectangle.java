package project006;

public class Rectangle implements Shape {

    private static int counter = 201;

    private String shapeId;
    private String color;
    private String material;

    private double width;
    private double height;

    public Rectangle(double width,
                     double height,
                     String color,
                     String material) {

        this.shapeId = "SH" + counter++;

        this.width = width;
        this.height = height;

        this.color = color;
        this.material = material;
    }

    @Override
    public double area() {
        return width * height;
    }

    @Override
    public double perimeter() {
        return 2 * (width + height);
    }

    @Override
    public void resize(double factor) {

        width = width * factor;
        height = height * factor;
    }

    @Override
    public void displayInfo() {

        System.out.println("\n===== Rectangle =====");
        System.out.println("--------------------------------");

        System.out.println("Shape ID   : " + shapeId);
        System.out.println("Color      : " + color);
        System.out.println("Material   : " + material);

        System.out.println("Area       : " + area());

        System.out.println("Perimeter  : "
                + perimeter());

        System.out.println("Width      : " + width);

        System.out.println("Height     : " + height);
    }
}