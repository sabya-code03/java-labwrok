class Gen<T> {
    private T ob;
    
    Gen(T o) { ob = o; }
    
    T getob() { return ob; }
    
    void showType() {
        System.out.println("Type T is: " + ob.getClass().getName());
    }
}

public class SimpleGenDemo {
    public static void main(String[] args) {
        Gen<Integer> iob = new Gen<>(88);
        iob.showType();
        System.out.println("Value: " + iob.getob());
        
        Gen<String> strob = new Gen<>("Generics Test");
        strob.showType();
        System.out.println("Value: " + strob.getob());
    }
}