public class Exercise9_1 {
  public static void main(String[] args) {
    // Create two Rectangle objects
    Rectangle r1 = new Rectangle(4, 40);
    Rectangle r2 = new Rectangle(3.5, 35.9);

    // Display Rectangle 1
    System.out.println("Rectangle 1:");
    System.out.println("Width: " + r1.width);
    System.out.println("Height: " + r1.height);
    System.out.println("Area: " + r1.getArea());
    System.out.println("Perimeter: " + r1.getPerimeter());

    // Display Rectangle 2
    System.out.println("\nRectangle 2:");
    System.out.println("Width: " + r2.width);
    System.out.println("Height: " + r2.height);
    System.out.println("Area: " + r2.getArea());
    System.out.println("Perimeter: " + r2.getPerimeter());
  }
}

class Rectangle {
  // Data fields
  double width = 1.0;
  double height = 1.0;

  // No-arg constructor
  public Rectangle() {
  }

  // Constructor with specified width and height
  public Rectangle(double width, double height) {
    this.width = width;
    this.height = height;
  }

  // Return area
  public double getArea() {
    return width * height;
  }

  // Return perimeter
  public double getPerimeter() {
    return 2 * (width + height);
  }
}