import java.util.Arrays;

// 4.5: Array of Object References
class Student {
    int roll;
    String name;
    Student(int roll, String name) { this.roll = roll; this.name = name; }
    public String toString() { return "Roll: " + roll + ", Name: " + name; }
}

public class ArraysLab {
    public static void main(String[] args) {
        // 4.1: 1D Array Processing
        int[] arr1D = {5, 10, 15, 20};
        int sum = 0, max = arr1D[0], min = arr1D[0];
        for (int i = 0; i < arr1D.length; i++) {
            sum += arr1D[i];
            if (arr1D[i] > max) max = arr1D[i];
            if (arr1D[i] < min) min = arr1D[i];
        }
        System.out.println("4.1 Sum: " + sum + ", Avg: " + (sum / (double)arr1D.length));

        // 4.2: Ragged 2D Arrays
        int[][] ragged = new int[3][];
        ragged[0] = new int[2];
        ragged[1] = new int[3];
        ragged[2] = new int[4];
        System.out.println("4.2 Ragged Array Created with rows: " + ragged.length);

        // 4.3: System Array Copying
        int[] src = {1, 2, 3, 4, 5, 6};
        int[] dest = new int[6];
        System.arraycopy(src, 2, dest, 1, 4); // Copies {3,4,5,6} to dest starting at index 1

        // 4.4: Arrays Utilities
        int[] unsorted = {9, 3, 1, 7, 5};
        Arrays.sort(unsorted);
        int index = Arrays.binarySearch(unsorted, 7);
        System.out.println("4.4 Element 7 found at sorted index: " + index);
        Arrays.fill(unsorted, 0, 2, 0); // Fills first two elements with 0

        // 4.5: Object Array
        Student[] list = new Student[3];
        list[0] = new Student(1, "Alice");
        list[1] = new Student(2, "Bob");
        list[2] = new Student(3, "Charlie");
        for (Student s : list) {
            System.out.println(s.toString());
        }
    }
}