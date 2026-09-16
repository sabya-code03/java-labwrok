class C {
    public C() { System.out.println("C: Grandparent constructor"); }
}

class D extends C {
    public D() { System.out.println("D: Parent constructor"); }
}

class E extends D {
    public E() { System.out.println("E: Child constructor"); }
}

public class WAP3_2 {
    public static void main(String[] args) {
        // Instantiating E will automatically call D's constructor, which calls C's constructor
        new E(); 
    }
}

