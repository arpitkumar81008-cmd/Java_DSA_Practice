import java.util.Arrays;

/**
 * LeetCode #283 — Move Zeroes (LeetCode 75 #10)
 * Link: https://leetcode.com/problems/move-zeroes/
 * Solved: 2026-12-29
 */
public class LC0283_MoveZeroes_2026_12_29 {

    /**
     * Iteration 1 (Nested scan with labeled `break loop`):
     * Time: O(n^2) | Space: O(1) | Benchmark: 31 ms (Beats 5.79%) | 47.11 MB (72.52%)
     */
    public void moveZeroesV1(int[] nums) {
        loop:
        for (int i = 0; i < nums.length - 1; i++) {
            if (nums[i] == 0) {
                int j = i;
                while (nums[++j] == 0) {
                    if (j == nums.length - 1) {
                        break loop;
                    }
                }
                nums[i] = nums[j];
                nums[j] = 0;
            }
        }
    }

    /**
     * Iteration 2 (Two-pass write pointer + trailing zero fill):
     * Time: O(n) | Space: O(1) | Benchmark: 2 ms (Beats 97.78%) | 47.39 MB (36.18%)
     */
    public void moveZeroesV2(int[] nums) {
        int insertPosition = 0;
        for (int n : nums) {
            if (n != 0) {
                nums[insertPosition++] = n;
            }
        }
        for (int i = insertPosition; i < nums.length; i++) {
            nums[i] = 0;
        }
    }

    /**
     * Iteration 3 (Final — Optimal single-pass minimal writes):
     * Time: O(n) | Space: O(1) | Benchmark: 2 ms (Beats 97.78%) | 47.16 MB (72.52%)
     */
    public void moveZeroes(int[] nums) {
        int insertPosition = 0;
        for (int i = 0; i < nums.length; i++) {
            if (nums[i] != 0) {
                nums[insertPosition] = nums[i];
                if (i != insertPosition) {
                    nums[i] = 0;
                }
                insertPosition++;
            }
        }
    }

    public static void main(String[] args) {
        LC0283_MoveZeroes_2026_12_29 solver = new LC0283_MoveZeroes_2026_12_29();
        int[] t1 = {0, 1, 0, 3, 12};
        solver.moveZeroes(t1);
        System.out.println("[0,1,0,3,12] -> " + Arrays.toString(t1)); // Expected: [1, 3, 12, 0, 0]

        int[] t2 = {0};
        solver.moveZeroes(t2);
        System.out.println("[0]          -> " + Arrays.toString(t2)); // Expected: [0]
    }
}
