package project005;

public abstract class Shape {

    private static int counter = 101;
    private String shapeId;

    public Shape() {
        this.shapeId = "SH" + counter++;
    }

    public String getShapeId() {
        return shapeId;
    }

    abstract double area();

    abstract double perimeter(); // NEW FEATURE
}