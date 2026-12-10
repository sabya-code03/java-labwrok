import java.util.Scanner;

// 1.5: User-Defined Checked Exception
class InvalidAgeException extends Exception {
    public InvalidAgeException(String message) {
        super(message);
    }
}

public class ExceptionHandlingLab {
    
    // 1.4: Explicit Generation using throw and throws
    public static void validateAge(int age) throws IllegalArgumentException {
        if (age < 0) throw new IllegalArgumentException("Age cannot be negative.");
    }

    // 1.5: Voter Validator
    public static void checkEligibility(int age) throws InvalidAgeException {
        if (age < 18) throw new InvalidAgeException("Not eligible to vote.");
        System.out.println("Eligible to vote.");
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // 1.1: Basic Division by Zero Guarding
        try {
            int num = 10, den = 0;
            int res = num / den;
            System.out.println("Result: " + res);
        } catch (ArithmeticException e) {
            System.out.println("1.1 Error: Division by zero is not allowed.");
        }

        // 1.2: Multiple Catch Clauses & Subclass Ordering
        try {
            int[] arr = new int[2];
            arr[3] = 10 / 0; // Triggers ArithmeticException first
        } catch (ArithmeticException e) {
            System.out.println("1.2 Caught ArithmeticException");
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("1.2 Caught ArrayIndexOutOfBoundsException");
        } catch (Exception e) {
            System.out.println("1.2 Caught generic Exception");
        }

        // 1.3: Nested Try Statements
        try {
            try {
                int[] arr = {1};
                System.out.println(arr[5]);
            } catch (NullPointerException e) {
                System.out.println("Inner catch");
            }
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("1.3 Handled in outer catch: " + e);
        }

        // 1.4 & 1.5 Execution
        try {
            validateAge(20);
            checkEligibility(16);
        } catch (InvalidAgeException e) {
            System.out.println("1.5 Caught Custom Exception: " + e.getMessage());
        } finally {
            System.out.println("1.5 Finally block executed.");
        }
        scanner.close();
    }
}