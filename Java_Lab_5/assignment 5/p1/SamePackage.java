package p1;

class SamePackage {
    SamePackage() {
        Protection p = new Protection();
        System.out.println("same package constructor");
        System.out.println("n = " + p.n); // Accessible (default)
        // System.out.println("n_pri = " + p.n_pri);
        // COMPILER ERROR: n_pri is private in p1.Protection
        System.out.println("n_pro = " + p.n_pro); // Accessible (protected)
        System.out.println("n_pub = " + p.n_pub); // Accessible (public)
    }
}