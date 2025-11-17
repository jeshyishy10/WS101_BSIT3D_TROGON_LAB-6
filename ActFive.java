/**
 * @param length Fields (attributes)
 */
record Rectangle(double length, double width) {



    public double calculateArea() {
        return length * width;
    }
}


public class ActFive {
    static void main() {
        System.out.println("=== Rectangle Class Demo ===");

        Rectangle rectangle1 = new Rectangle(5, 3);
        Rectangle rectangle2 = new Rectangle(7.5, 4.2);
        Rectangle rectangle3 = new Rectangle(10, 10);


        System.out.println("\nRectangle 1:");
        System.out.println("Length: " + rectangle1.length());
        System.out.println("Width: " + rectangle1.width());
        System.out.println("Area: " + rectangle1.calculateArea());

        System.out.println("\nRectangle 2:");
        System.out.println("Length: " + rectangle2.length());
        System.out.println("Width: " + rectangle2.width());
        System.out.println("Area: " + rectangle2.calculateArea());

        System.out.println("\nRectangle 3:");
        System.out.println("Length: " + rectangle3.length());
        System.out.println("Width: " + rectangle3.width());
        System.out.println("Area: " + rectangle3.calculateArea());

        System.out.println("\n--- Summary ---");
        System.out.println("Total area of all rectangles: " +
                (rectangle1.calculateArea() +
                        rectangle2.calculateArea() +
                        rectangle3.calculateArea()));
    }
}