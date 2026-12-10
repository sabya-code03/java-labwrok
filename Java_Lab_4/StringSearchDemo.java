public class StringSearchDemo {
    public static void main(String[] args) {
        String text = "Object Oriented Programming in Java";
        
        System.out.println("Char at index 7: " + text.charAt(7));
        System.out.println("First 'o' index: " + text.indexOf('o'));
        System.out.println("Last 'a' index: " + text.lastIndexOf('a'));
        System.out.println("Contains 'Oriented': " + text.contains("Oriented"));
    }
}