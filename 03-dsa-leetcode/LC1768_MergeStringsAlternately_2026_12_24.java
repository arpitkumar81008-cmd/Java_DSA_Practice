/**
 * LeetCode #1768 — Merge Strings Alternately (LeetCode 75 #1)
 * Link: https://leetcode.com/problems/merge-strings-alternately/
 * Solved: 2026-12-24
 */
public class LC1768_MergeStringsAlternately_2026_12_24 {

    /**
     * Iteration 1 (Default StringBuilder capacity):
     * Time: O(n + m) | Space: O(n + m) | Benchmark: 1 ms (97.90%) | 42.64 MB (44.32%)
     */
    public String mergeAlternatelyV1(String word1, String word2) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < word1.length() || i < word2.length(); i++) {
            if (i < word1.length()) {
                sb.append(word1.charAt(i));
            }
            if (i < word2.length()) {
                sb.append(word2.charAt(i));
            }
        }
        return sb.toString();
    }

    /**
     * Iteration 2 (Final — Pre-sized StringBuilder to avoid internal array resizing):
     * Time: O(n + m) | Space: O(n + m) | Benchmark: 1 ms (97.90%) | 42.44 MB (73.11%)
     */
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
        System.out.println("V1: abc + pqr  -> " + solver.mergeAlternatelyV1("abc", "pqr")); // Expected: apbqcr
        System.out.println("V2: ab  + pqrs -> " + solver.mergeAlternately("ab", "pqrs"));   // Expected: apbqrs
        System.out.println("V2: abcd + pq  -> " + solver.mergeAlternately("abcd", "pq"));   // Expected: apbqcd
    }
}
