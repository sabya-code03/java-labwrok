class A {
    private int length;
    private int width;

    // Overloaded Constructor 1: Default
    public A() {
        this.length = 1;
        this.width = 1;
    }

    // Overloaded Constructor 2: Parameterized dimensions
    public A(int length, int width) {
        this.length = length;
        this.width = width;
    }

    // Overloaded Method 1: No args returns standard area
    public int area() {
        return this.length * this.width;
    }

    // Overloaded Method 2: Scale integer factor
    public int area(int scale) {
        return (this.length * scale) * (this.width * scale);
    }
}

public class WAP1_3 {
    public static void main(String[] args) {
        // Testing default constructor
        A defaultBox = new A();
        System.out.println("Default Area: " + defaultBox.area());

        // Testing parameterized constructor
        A customBox = new A(5, 4);
        System.out.println("Standard Area (5x4): " + customBox.area());

        // Testing overloaded scaled area method (scale factor = 2)
        System.out.println("Scaled Area (scale = 2): " + customBox.area(2));
    }
}

