public class Rectangle {
    double length;
    double breadth;

    public Rectangle() {
        length = 1.0;
        breadth = 1.0;
    }

    public Rectangle(double side) {
        this.length = side;
        this.breadth = side;
    }

    public Rectangle(double length, double breadth) {
        this.length = length;
        this.breadth = breadth;
    }

    public double calculateArea() {
        return length * breadth;
    }

    public static void main(String[] args) {
        Rectangle r1 = new Rectangle();
        Rectangle r2 = new Rectangle(10.00);
        Rectangle r3 = new Rectangle(10.00, 12.00);

        System.out.println("Area of r1: " + r1.calculateArea());
        System.out.println("Area of r2: " + r2.calculateArea());
        System.out.println("Area of r3: " + r3.calculateArea());
    }
}