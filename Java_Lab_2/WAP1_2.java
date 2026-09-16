class A {
    // No-arg display
    public void display() {
        System.out.println("Default display call");
    }

    // Overloaded with an integer param
    public void display(int value) {
        System.out.println("Integer value: " + value);
    }

    // Overloaded with a String and count param
    public void display(String msg, int times) {
        for (int i = 0; i < times; i++) {
            System.out.print(msg + " ");
        }
        System.out.println();
    }
}

public class WAP1_2 {
    public static void main(String[] args) {
        A obj = new A();

        // 1. No-arg display
        obj.display();

        // 2. Display with integer
        obj.display(42);

        // 3. Display with string and repeat count
        obj.display("Hello", 3);
    }
}

