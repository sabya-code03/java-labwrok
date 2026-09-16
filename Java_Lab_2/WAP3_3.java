class C {
    public void show() {
        System.out.println("Base show() in C");
    }
}

class D extends C {
    @Override
    public void show() {
        System.out.println("Overridden show() in D");
    }
}
public class WAP3_3 {
    public static void main(String[] args) {
        // Runtime Polymorphism: Parent reference holding a Child object
        C ref = new D();
        ref.show(); // Prints the overridden version in D
    }
}

