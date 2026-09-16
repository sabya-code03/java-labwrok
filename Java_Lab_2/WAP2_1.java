class B {
    private static int instanceCount = 0; // Shared field

    public B() {
        instanceCount++; // Increment on each instantiation
    }

    public static int getInstanceCount() {
        return instanceCount;
    }
}
public class WAP2_1 {
    public static void main(String[] args) {
        // Instantiate the class multiple times
        new B();
        new B();
        new B();
        new B();
        
        // Access the static method directly using the class name
        System.out.println("Total instances created: " + B.getInstanceCount());
    }
}

