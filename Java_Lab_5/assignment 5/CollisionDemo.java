import alpha.geometry.*;
import beta.chemistry.*;

public class CollisionDemo {
    public static void main(String[] args) {
        // Element e; // COMPILER ERROR: Reference to Element is ambiguous!
        // Resolution via Fully Qualified Names (FQN):
        alpha.geometry.Element geoElem = new alpha.geometry.Element();
        beta.chemistry.Element chemElem = new beta.chemistry.Element();
        geoElem.draw();
        chemElem.react();
    }
}