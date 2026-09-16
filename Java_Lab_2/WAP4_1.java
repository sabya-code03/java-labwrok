// Example 1: Pure Algebraic Interface
interface A {
    void process();
}
class B implements A {
    public void process() {
        System.out.println("Class B processing algebra");
    }
}

// Example 2: Simple Marks Domain
interface Marks {
    void displayMarks();
}
class StudentMarks implements Marks {
    private int score = 95;
    public void displayMarks() {
        System.out.println("Acquired academic score: " + score);
    }
}
public class WAP4_1 {
    public static void main(String[] args) {
        // Testing Example 1
        A obj1 = new B();
        obj1.process();

        // Testing Example 2
        Marks obj2 = new StudentMarks();
        obj2.displayMarks();
    }
}

