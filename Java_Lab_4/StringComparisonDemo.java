public class StringComparisonDemo {
    public static void main(String[] args) {
        String s1 = "Java";
        String s2 = new String("Java");
        
        System.out.println("s1==s2: " + (s1==s2)); // false (reference comparison)
        System.out.println("s1.equals(s2): " + s1.equals(s2)); // true (content comparison)
        
        String a = "Apple", b = "Banana";
        System.out.println("Comparison Result: " + a.compareTo(b)); // Negative -> 'Apple' < 'Banana'
    }
}