/**
 * LeetCode #1768 — Merge Strings Alternately (LeetCode 75 #1)
 * Link: https://leetcode.com/problems/merge-strings-alternately/
 * Time Complexity: O(n + m) | Space Complexity: O(n + m)
 * Benchmark: 1 ms (Beats 97.90%) | 42.44 MB (Beats 73.11%)
 * Solved: 2026-12-24
 */
public class LC1768_MergeStringsAlternately_2026_12_24 {

    public String mergeAlternately(String word1, String word2) {
        int len1 = word1.length(), len2 = word2.length();
        StringBuilder sb = new StringBuilder(len1 + len2);
        for (int i = 0; i < len1 || i < len2; i++) {
            if (i < len1) {
                sb.append(word1.charAt(i));
            }
            if (i < len2) {
                sb.append(word2.charAt(i));
            }
        }
        return sb.toString();
    }

    public static void main(String[] args) {
        LC1768_MergeStringsAlternately_2026_12_24 solver = new LC1768_MergeStringsAlternately_2026_12_24();
        System.out.println("abc + pqr  -> " + solver.mergeAlternately("abc", "pqr"));    // Expected: apbqcr
        System.out.println("ab  + pqrs -> " + solver.mergeAlternately("ab", "pqrs"));    // Expected: apbqrs
        System.out.println("abcd + pq  -> " + solver.mergeAlternately("abcd", "pq"));    // Expected: apbqcd
    }
}
