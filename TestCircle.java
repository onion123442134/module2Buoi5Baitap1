public class TestCircle {
    public static void main(String[] args) {
        Circle c1 = new Circle(2);
        System.out.println("Radius: " + c1.getRadius());
        System.out.println("Area: " + c1.getArea());
        System.out.println("Color: " + c1.getColor());
        Circle c2 = new Circle(3);
        System.out.println("Radius: " + c2.getRadius());
        System.out.println("Area: " + c2.getArea());
    }
}
