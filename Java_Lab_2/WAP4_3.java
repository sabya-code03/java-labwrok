// Example 1: Class C extending class B & implementing A1, A2
interface A1 { void actionOne(); }
interface A2 { void actionTwo(); }
class B {
    public void printBase() { System.out.println("Concrete class B"); }
}
class C extends B implements A1, A2 {
    public void actionOne() { System.out.println("Action 1 completed"); }
    public void actionTwo() { System.out.println("Action 2 completed"); }
}

// Example 2: Result extending Student and implementing Marks, Sports
interface Marks { void viewAcademicMarks(); }
interface Sports { void viewSportsActivity(); }
class Student {
    protected String name = "Alice";
    public void viewProfile() { System.out.println("Profile Name: " + name); }
}
class Result extends Student implements Marks, Sports {
    public void viewAcademicMarks() { System.out.println("Marks: Grade A"); }
    public void viewSportsActivity() { System.out.println("Sports: Captain of Team"); }
}

public class WAP4_3 {
    public static void main(String[] args) {
        // Testing Example 1
        C obj1 = new C();
        obj1.printBase();
        obj1.actionOne();
        obj1.actionTwo();

        // Testing Example 2
        Result obj2 = new Result();
        obj2.viewProfile();
        obj2.viewAcademicMarks();
        obj2.viewSportsActivity();
    }
}


