class C {
    protected int val;
    public C(int val) {
        this.val = val;
    }
}

class D extends C {
    private int multiplier;
    
    public D(int val, int multiplier) {
        super(val); 
        this.multiplier = multiplier;
    }
    
    // Adding this method "uses" the multiplier variable, removing the yellow line
    public void displayValues() {
        System.out.println("Parent val (inherited): " + val);
        System.out.println("Child multiplier: " + multiplier);
        System.out.println("Total calculated: " + (val * multiplier));
    }
}
public class WAP3_1 {
    public static void main(String[] args) {
        D obj = new D(50, 5);
        
        // Calling this method "uses" the obj variable, removing the yellow line
        obj.displayValues(); 
    }
}

