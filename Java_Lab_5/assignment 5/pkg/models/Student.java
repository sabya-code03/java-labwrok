package pkg.models;
import pkg.interfaces.Displayable;

public class Student implements Displayable {
    private String name;
    
    public Student(String name) { this.name = name; }
    
    // MUST be explicitly public! Omitting 'public' causes a compiler error.
    @Override
    public void showDetails() {
        System.out.println("Student Name: " + name);
    }
}