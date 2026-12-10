public class StringConversionDemo {
    public static void main(String[] args) {
        double price = 149.99;
        boolean inStock = true;
        
        String strPrice = String.valueOf(price);
        String strStock = String.valueOf(inStock);
        
        String messyText = " Clean Code Java ";
        System.out.println("Sanitized Text: '" + messyText.trim() + "'");
        System.out.println("Converted Strings: " + strPrice + " | " + strStock);
    }
}
