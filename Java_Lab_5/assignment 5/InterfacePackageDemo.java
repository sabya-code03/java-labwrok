import pkg.interfaces.Displayable;
import pkg.models.Student;

public class InterfacePackageDemo {
    public static void main(String[] args) {
        Displayable d = new Student("Ananya Sharma");
        d.showDetails();
    }
}