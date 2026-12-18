package w3;

public class Circle implements Shape {

    private double r;

    public Circle(double r) {
        if (r <= 0) throw new IllegalArgumentException("半径必须大于 0");
        this.r = r;
    }

    @Override
    public double area() {
        return Math.PI * r * r;
    }

    @Override
    public double perimeter() {
        return 2 * Math.PI * r;
    }
}