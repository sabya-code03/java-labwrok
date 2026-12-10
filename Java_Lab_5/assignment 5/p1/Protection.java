package p1;

public class Protection {
    int n = 1; // Default (package-private)
    private int n_pri = 2; // Private to Protection
    protected int n_pro = 3; // Protected
    public int n_pub = 4; // Public

    public Protection() {
        System.out.println("base constructor");
        System.out.println("n = " + n);
        System.out.println("n_pri = " + n_pri);
        System.out.println("n_pro = " + n_pro);
        System.out.println("n_pub = " + n_pub);
    }
}