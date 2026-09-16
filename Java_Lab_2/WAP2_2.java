class B {
    public static void printSum(String label, int... numbers) {
        int sum = 0;
        for (int num : numbers) {
            sum += num;
        }
        // Moved the print statement outside the loop for correct total output
        System.out.println(label + ": " + sum);
    }
}


public class WAP2_2 {
    public static void main(String[] args) {
        // Pass a label and any number of integers
        B.printSum("First Batch", 10, 20, 30);
        B.printSum("Second Batch", 5, 15, 25, 35, 45);
        B.printSum("Empty Batch"); // Will output 0
    }
}


