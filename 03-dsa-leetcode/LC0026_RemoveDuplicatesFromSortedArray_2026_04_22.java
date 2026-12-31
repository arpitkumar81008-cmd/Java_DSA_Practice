import java.util.Arrays;

/**
 * LeetCode #26 — Remove Duplicates from Sorted Array (Top Interview 150)
 * Link: https://leetcode.com/problems/remove-duplicates-from-sorted-array/
 * Time Complexity: O(n) | Space Complexity: O(1)
 * Benchmark: 0 ms | 46.5 MB
 * Solved: 2026-04-22
 */
public class LC0026_RemoveDuplicatesFromSortedArray_2026_04_22 {

    public int removeDuplicates(int[] nums) {
        int newIndex = 0;
        for (int val : nums) {
            if (val > nums[newIndex]) {
                nums[++newIndex] = val;
            }
        }
        return ++newIndex;
    }

    public static void main(String[] args) {
        LC0026_RemoveDuplicatesFromSortedArray_2026_04_22 solver = new LC0026_RemoveDuplicatesFromSortedArray_2026_04_22();
        int[] t1 = {1, 1, 2};
        int k1 = solver.removeDuplicates(t1);
        System.out.println("k=" + k1 + ", arr=" + Arrays.toString(Arrays.copyOf(t1, k1))); // Expected: k=2, [1, 2]

        int[] t2 = {0, 0, 1, 1, 1, 2, 2, 3, 3, 4};
        int k2 = solver.removeDuplicates(t2);
        System.out.println("k=" + k2 + ", arr=" + Arrays.toString(Arrays.copyOf(t2, k2))); // Expected: k=5, [0, 1, 2, 3, 4]
    }
}
