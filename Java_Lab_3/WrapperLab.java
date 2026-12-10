public class WrapperLab {
    // 3.2: Autoboxing and Auto-Unboxing
    public static int calculateSquare(Integer obj) {
        return obj * obj; // Auto-unboxing
    }

    public static void main(String[] args) {
        // 3.1: Explicit Boxing and Unboxing
        Integer intObj = Integer.parseInt("42");
        Double doubleObj = Double.valueOf(3.14);
        int primitiveInt = intObj.intValue();
        
        // Use the variables to remove yellow lines
        System.out.println("3.1 Double Object: " + doubleObj);
        System.out.println("3.1 Primitive Int: " + primitiveInt);
        
        // 3.3: Wrapper Objects in Expressions and Loops
        Integer count = 0;
        count++; // Autoboxing and unboxing in expression
        for (Integer i = 0; i < 3; i++) {
            System.out.print(i + " ");
        }
        System.out.println();

        // 3.4: String Parsing
        try {
            int parsedInt = Integer.parseInt("123");
            double parsedDouble = Double.parseDouble("45.67");
            
            // Use the valid parsed variables
            System.out.println("3.4 Parsed Int: " + parsedInt);
            System.out.println("3.4 Parsed Double: " + parsedDouble);
            
            int badParse = Integer.parseInt("ABC"); 
            System.out.println("This won't print: " + badParse); // Removes yellow line for badParse
            
        } catch (NumberFormatException e) {
            System.out.println("3.4 Caught invalid number format.");
        }

        // 3.5: Utility Base Conversions
        int num = 255;
        System.out.println("Binary: " + Integer.toBinaryString(num));
        System.out.println("Octal: " + Integer.toOctalString(num));
        System.out.println("Hex: " + Integer.toHexString(num));
    }
}