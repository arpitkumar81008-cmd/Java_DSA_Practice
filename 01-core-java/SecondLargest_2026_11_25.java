import java.util.Arrays;

public class SecondLargest_2026_11_25 {

    /**
     * Return the DISTINCT second-largest integer in arr.
     * Return -1 if no distinct second-largest element exists (e.g., all equal or length < 2).
     */
    public static int secondLargest(int[] arr) {
        int largest = Integer.MIN_VALUE;
        int secondLargest = Integer.MIN_VALUE;
        for (int num : arr) {
            if (num > largest) {
                secondLargest = largest;
                largest = num;
            } else if (num > secondLargest && num < largest) {
                secondLargest = num;
            }
        }
        if (secondLargest != Integer.MIN_VALUE) {
            return secondLargest;
        } else {
            return -1;
        }
    }

    public static void main(String[] args) {
        int[][] tests = {
            {10, 50, 30},     // Expected: 30
            {50, 30, 10},     // Expected: 30
            {50, 50, 30},     // Expected: 30
            {5, 5, 5},        // Expected: -1
            {10}              // Expected: -1
        };

        for (int[] test : tests) {
            System.out.println(Arrays.toString(test) + " -> " + secondLargest(test));
        }
    }
}
