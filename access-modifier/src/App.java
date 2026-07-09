import circle.Circle;

public class App {
    public static class Circle_sub extends Circle {
        double radius_from_parent = getRadius();
        String color = getColor();

        public Circle_sub() {
            System.out.println(radius_from_parent);
            System.out.println(color);
        }

        @Override
        public double getArea() {
            double radius = super.getRadius();
            double area = Math.pow(radius, 2) * Math.PI;
            return area;
        }

    }

    public static void main(String[] args) throws Exception {
        // Circle circle = new Circle(5.0);

        // circle.getRadius();
        // System.out.println("Radius = " + circle.getRadius());
        // System.out.println("Area = " + circle.getArea() + "");

        Circle_sub circle_sub = new Circle_sub();
        System.out.println("Area = " + circle_sub.getArea());

    }
}
