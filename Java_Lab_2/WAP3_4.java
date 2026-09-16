class C {
    public int count = 100;
    
    public void show() {
        System.out.println("Parent class action");
    }
}

class D extends C {
    public int count = 200; // Hides count in C
    
    @Override
    public void show() {
        super.show(); // Bypasses override to invoke parent's logic
        System.out.println("Child count: " + this.count);
        System.out.println("Parent count via super: " + super.count);
    }
}

public class WAP3_4 {
    public static void main(String[] args) {
        D obj = new D();
        obj.show();
    }
}

