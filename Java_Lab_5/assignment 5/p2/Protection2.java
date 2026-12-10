package p2;

public class Protection2 extends p1.Protection {
    public Protection2() {
        System.out.println("derived other package constructor");
        // System.out.println("n = " + n);
        // COMPILER ERROR: n is not public; cannot be accessed from outside package
        // System.out.println("n_pri = " + n_pri);
        // COMPILER ERROR: n_pri has private access in p1.Protection
        System.out.println("n_pro = " + n_pro); // Accessible (protected inheritance)
        System.out.println("n_pub = " + n_pub); // Accessible (public)
    }
}