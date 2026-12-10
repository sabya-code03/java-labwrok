import com.university.*; 
// Imports Faculty, but NOT Course!
import com.university.department.*; // MUST be explicitly imported for Course!

public class HierarchyDemo {
    public static void main(String[] args) {
        Faculty f = new Faculty();
        Course c = new Course(); // Requires sub-package import!
        f.showFaculty();
        c.showCourse();
    }
}