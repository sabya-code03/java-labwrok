package p2;

class OtherPackage {
    OtherPackage() {
        p1.Protection p = new p1.Protection();
        System.out.println("other package constructor");
        // System.out.println("n = " + p.n); // COMPILER ERROR: default access
        // System.out.println("n_pri = " + p.n_pri); // COMPILER ERROR: private access
        // System.out.println("n_pro = " + p.n_pro); // COMPILER ERROR: protected access
        System.out.println("n_pub = " + p.n_pub); // Accessible (public only)
    }
}