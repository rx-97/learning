package w3;

public class Rectangle implements Shape{
    private double length;
    private double height;
    public Rectangle(double length, double width) {
        this.length = length;
        this.height = width;
    }

    @Override
    public double area() {
        return length * height;
    }

    @Override
    public double perimeter() {
        return 2 * (length + height);
    }
}