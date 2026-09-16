// Example 1: Class C implementing interface A and B
interface A { void setup(); }
interface B { void terminate(); }
class C implements A, B {
    public void setup() { System.out.println("Initializing system modules"); }
    public void terminate() { System.out.println("System successfully halted"); }
}

// Example 2: Student implementing Academic and CoCurricular
interface Academic { void getSubjectGrade(); }
interface CoCurricular { void getExtracurricularPerformance(); }
class Student implements Academic, CoCurricular {
    public void getSubjectGrade() { System.out.println("Academic Rank: 1st"); }
    public void getExtracurricularPerformance() { System.out.println("Activity level: Excellent"); }
}

public class WAP4_4 {
    public static void main(String[] args) {
        // Testing Example 1
        C obj1 = new C();
        obj1.setup();
        obj1.terminate();

        // Testing Example 2
        Student obj2 = new Student();
        obj2.getSubjectGrade();
        obj2.getExtracurricularPerformance();
    }
}

