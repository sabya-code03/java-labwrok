public class StringImmutabilityDemo {
    public static void main(String[] args) {
        char[] chars = { 'J', 'a', 'v', 'a',' ', 'S', 'E' };
        String s1 = new String(chars);
        String s2 = " Language";
        String s3 = s1.concat(s2);
        
        System.out.println("sl after concat: " + s1); // Unchanged!
        System.out.println("s3 (New String): " + s3);
    }
}