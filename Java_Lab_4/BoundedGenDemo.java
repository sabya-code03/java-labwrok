class Stats<T extends Number> {
    T[] nums;
    
    Stats (T[] o) { nums = o; }
    
    double average() {
        double sum = 0.0;
        for (T num : nums) {
            sum += num.doubleValue();
        }
        return sum / nums.length;
    }
}

public class BoundedGenDemo {
    public static void main(String[] args) {
        Integer[] iNums = { 1, 2, 3, 4, 5 };
        Stats<Integer> iStats = new Stats<>(iNums);
        System.out.println("Integer Average: " + iStats.average());
    }
}