package circle;

public class Circle {
    private double radius = 1.0;
    private String color = "RED";

    public Circle() {
    }

    protected Circle(double radius) {
        this.radius = radius;
    }

    protected double getRadius() {
        return this.radius;
    }

    protected String getColor() {
        return this.color;
    }

    protected double getArea() {
        double area = Math.pow(this.radius, 2) * Math.PI;
        return area;
    }
}
