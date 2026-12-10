public class StringBufferDemo {
    public static void main(String[] args) {
        StringBuffer sb = new StringBuffer("Java");
        
        sb.append(" Programming");
        System.out.println("After Append: " + sb);
        
        sb.insert(4, "SE");
        System.out.println("After Insert: " + sb);
        
        sb.reverse();
        System.out.println("After Reverse: " + sb);
    }
}