class B {
    // Varargs for Strings
    public static void display(String... items) {
        for (String s : items) {
            System.out.print(s + " ");
        }
        System.out.println();
    }

    // Varargs for floats and doubles
    public static void display(double... items) {
        double sum = 0.0;
        for (double d : items) {
            sum += d;
        }
        System.out.println("Sum of doubles: " + sum);
    }

    // Varargs for chars
    public static void display(char... items) {
        for(char c : items) {
            System.out.print(c);
        }
        System.out.println();
    }

    // Varargs for any object class (Generic reference)
    public static void display(Object... items) {
        System.out.print("Objects processed: ");
        for(Object obj : items) {
            System.out.print(obj.getClass().getSimpleName() + " ");
        }
        System.out.println();
    }
}
public class WAP2_3 {
    public static void main(String[] args) {
        // Testing String varargs
        B.display("Welcome", "to", "OOP", "Lab");

        // Testing double varargs
        B.display(new double[] {1.5, 2.5, 3.5});

        // Testing char varargs
        B.display(new char[]{'J', 'A', 'V', 'A'});

        // Testing Object varargs (can accept mixed types)
        B.display("Test String", 100, 45.5, new java.util.Date());
    }

}

