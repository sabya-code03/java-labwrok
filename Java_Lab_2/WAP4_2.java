
// Example 1: Interface Inheritance A->B
interface A {
    void stepOne();
}
interface B extends A {
    void stepTwo();
}
class C implements B {
    public void stepOne() { System.out.println("A: Executing step 1"); }
    public void stepTwo() { System.out.println("B: Executing step 2"); }
}

// Example 2: Student > Sports Interface Chain
interface Student {
    void displayIdentity();
}
interface Sports extends Student {
    void displayScore();
}
class Result implements Sports {
    public void displayIdentity() { System.out.println("ID: STU-8821"); }
    public void displayScore() { System.out.println("Sports Score: 9.2 GPA"); }
}


public class WAP4_2 {
    public static void main(String[] args) {
        // Testing Example 1
        C obj1 = new C();
        obj1.stepOne();
        obj1.stepTwo();

        // Testing Example 2
        Result obj2 = new Result();
        obj2.displayIdentity();
        obj2.displayScore();
    }
}
